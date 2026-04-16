package org.example.jobscraperapi.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.jobscraperapi.dto.JobDto;
import org.example.jobscraperapi.service.JobService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jobs")
@Tag(name = "Jobs API")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @GetMapping
    public List<JobDto> getAllJobs() {
        return jobService.getAllJobs();
    }

    @GetMapping("/{id}")
    public JobDto getJobById(@PathVariable Long id) {
        return jobService.getJobById(id);
    }

    @PostMapping
    public JobDto createJob(@RequestBody JobDto dto) {
        return jobService.createJob(dto);
    }

    @DeleteMapping("/{id}")
    public void deleteJob(@PathVariable Long id) {
        jobService.deleteJob(id);
    }
}