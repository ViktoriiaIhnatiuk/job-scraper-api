package org.example.jobscraperapi.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.safety.Safelist;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class JobScraperService {

    private final ObjectMapper mapper = new ObjectMapper();

    public static record JobInfo(String title, String location, String company, String link, List<String> tags, String description) {}

    public List<JobInfo> scrapeJobs() {
        List<JobInfo> jobList = new ArrayList<>();
        try {
            Document doc = Jsoup.connect("https://jobs.techstars.com/jobs")
                    .userAgent("Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/605.1.15")
                    .timeout(10000)
                    .get();

            Element script = doc.select("script#__NEXT_DATA__").first();
            if (script == null) return jobList;

            JsonNode root = mapper.readTree(script.html());
            JsonNode jobs = root.at("/props/pageProps/initialState/jobs/found");

            if (jobs.isArray()) {
                for (JsonNode j : jobs) {
                    Set<String> tagSet = new LinkedHashSet<>();

                    JsonNode org = j.path("organization");

                    JsonNode industryTags = org.path("industryTags");
                    if (industryTags.isArray()) {
                        for (JsonNode t : industryTags) {
                            tagSet.add(t.asText());
                        }
                    }

                    JsonNode topics = org.path("topics");
                    if (topics.isArray()) {
                        for (JsonNode t : topics) {
                            tagSet.add(t.asText());
                        }
                    }

                    j.path("job_functions").forEach(f -> {
                        String name = f.path("name").asText();
                        if (!name.isEmpty()) tagSet.add(name);
                    });


                    String mode = j.path("workMode").asText("");
                    if (!mode.isEmpty()) tagSet.add(mode.replace("_", " "));

                    String title = j.path("title").asText("N/A");
                    String companyName = org.path("name").asText("Techstars");
                    String location = j.path("locations").path(0).asText("Remote");
                    
                    String slug = j.path("slug").asText();
                    String link = j.path("url").asText();
                    if (link.isEmpty() || link.equals("null")) {
                        link = "https://jobs.techstars.com/jobs/" + slug;
                    }

                    String description = fetchDescription(link);

                    jobList.add(new JobInfo(title, location, companyName, link, new ArrayList<>(tagSet), description));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jobList;
    }

    private String fetchDescription(String url) {
        try {
            Thread.sleep(400);
            Document doc = Jsoup.connect(url)
                    .userAgent("Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7)")
                    .timeout(5000)
                    .get();

            String desc = doc.select("meta[property=og:description]").attr("content");
            if (desc.isEmpty()) desc = doc.select("meta[name=description]").attr("content");
            
            if (desc.isEmpty()) {
                Element body = doc.select("div[class*='description'], main").first();
                desc = (body != null) ? Jsoup.clean(body.html(), Safelist.none()) : "Details on site.";
            }

            return desc.replaceAll("About…See this.*", "").trim();
        } catch (Exception e) {
            return "Description available at the original job post.";
        }
    }
}