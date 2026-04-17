package org.example.jobscraperapi.controller;

import lombok.RequiredArgsConstructor;
import org.example.jobscraperapi.service.JobScraperService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/scraper")
@RequiredArgsConstructor
public class ScraperController {

    private final JobScraperService scraperService;

    @PostMapping("/run")
    public List<JobScraperService.JobInfo> runScraper() {
        return scraperService.scrapeJobs();
    }
}