package org.example.jobscraperapi.controller;

import lombok.RequiredArgsConstructor;
import org.example.jobscraperapi.service.JobScraperService;
import org.example.jobscraperapi.service.JobSyncService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/scraper")
@RequiredArgsConstructor
public class ScraperController {

    private final JobScraperService scraperService;

    private final JobSyncService syncService;

    @PostMapping("/run")
    public String runSyncManually() {
        syncService.performSync();
        return "Synchronization started and saved to database!";
    }
}