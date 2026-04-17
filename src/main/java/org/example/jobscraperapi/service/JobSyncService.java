package org.example.jobscraperapi.service;

import com.google.api.client.util.Value;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.jobscraperapi.model.Job;
import org.example.jobscraperapi.repository.JobRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class JobSyncService {

    private final JobScraperService scraperService;
    private final JobRepository jobRepository;
    @Value("${app.google-sheets-url}")
    private String googleScriptUrl;

    @Scheduled(fixedRate = 3600000)
    @Transactional
    public void performSync() {
        LocalDateTime start = LocalDateTime.now();
        log.info("Starting synchronization with Techstars...");

        List<JobScraperService.JobInfo> rawJobs = scraperService.scrapeJobs();
        
        if (rawJobs.isEmpty()) {
            log.warn("No jobs found during scraping!");
            return;
        }

        Set<String> currentSiteIds = rawJobs.stream()
                .map(this::extractExternalId)
                .collect(Collectors.toSet());

        for (JobScraperService.JobInfo info : rawJobs) {
            String extId = extractExternalId(info);
            
            Job job = jobRepository.findByExternalId(extId)
                    .orElse(new Job());

            job.setExternalId(extId);
            job.setTitle(info.title());
            job.setCompany(info.company());
            job.setLocation(info.location());
            job.setLink(info.link());
            job.setTags(info.tags());
            job.setDescription(info.description());

            jobRepository.save(job);
        }

        List<Job> dbJobs = jobRepository.findAll();
        List<Job> toDelete = dbJobs.stream()
                .filter(j -> !currentSiteIds.contains(j.getExternalId()))
                .collect(Collectors.toList());
        
        jobRepository.deleteAll(toDelete);

        log.info("Sync finished! Database now has {} jobs.", jobRepository.count());
        long durationMs = java.time.Duration.between(start, LocalDateTime.now()).toMillis();
        sendLogToSheets(rawJobs.size(), start, durationMs);
    }

    private String extractExternalId(JobScraperService.JobInfo info) {
        return info.link().substring(info.link().lastIndexOf("/") + 1);
    }

    private final String GOOGLE_SCRIPT_URL = googleScriptUrl;

    private void sendLogToSheets(int jobsCount, LocalDateTime startTime, long durationMs) {
        try {
            RestTemplate restTemplate = new RestTemplate();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

            Map<String, Object> logData = new HashMap<>();
            logData.put("startTime", startTime.format(formatter));
            logData.put("endTime", LocalDateTime.now().format(formatter));
            logData.put("count", jobsCount);
            logData.put("duration", durationMs + " ms");

            restTemplate.postForEntity(GOOGLE_SCRIPT_URL, logData, String.class);

            var response = restTemplate.postForEntity(GOOGLE_SCRIPT_URL, logData, String.class);

            log.info("Google Response Status: {}", response.getStatusCode());
            log.info("Google Response Body: {}", response.getBody());
            log.info("Log successfully sent to Google Sheets. Duration: {}ms", durationMs);
        } catch (Exception e) {
            log.error("Could not send log to Google Sheets: " + e.getMessage());
        }
    }
}