package org.example.jobscraperapi.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.example.jobscraperapi.dto.JobDto;
import org.example.jobscraperapi.service.JobService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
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

    @Operation(
            summary = "Get all jobs",
            description = "Returns paginated list of all jobs with sorting support"
    )
    @GetMapping
    public Page<JobDto> getAllJobs(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "id") String sortBy
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return jobService.getAllJobs(pageable);
    }

    @Operation(
            summary = "Get job by id",
            description = "Returns a single job by its unique ID"
    )
    @GetMapping("/{id}")
    public JobDto getJobById(@Parameter(description = "ID of the job")@PathVariable Long id) {
        return jobService.getJobById(id);
    }

    @Operation(
            summary = "Create new job",
            description = "Creates a new job vacancy in the database"
    )
    @PostMapping
    public JobDto createJob(@RequestBody @Valid JobDto dto) {
        return jobService.createJob(dto);
    }

    @Operation(
            summary = "Delete job",
            description = "Deletes a job by ID"
    )
    @DeleteMapping("/{id}")
    public void deleteJob(@Parameter(description = "ID of the job") @PathVariable Long id) {
        jobService.deleteJob(id);
    }

    @Operation(
            summary = "Search by title",
            description = "Returns a job by it's title"
    )
    @GetMapping("/search/title")
    public Page<JobDto> searchByTitle(@Parameter(description = "title of the job")@RequestParam String title, @PageableDefault(size = 10) Pageable pageable) {
        Pageable safePageable = PageRequest.of(
                pageable.getPageNumber(),
                pageable.getPageSize()
        );
        return jobService.searchJobByTitle(title, safePageable);
    }

    @Operation(
            summary = "Search by company",
            description = "Returns a job by hiring company name"
    )
    @GetMapping("/search/company")
    public Page<JobDto> searchByCompany(@Parameter(description = "hiring company name")@RequestParam String company, @PageableDefault(size = 10) Pageable pageable) {
        Pageable safePageable = PageRequest.of(
                pageable.getPageNumber(),
                pageable.getPageSize());
        return jobService.searchJobByCompany(company, safePageable);
    }
    @Operation(
            summary = "Search by tags",
            description = "Returns jobs that match any of the provided tags"
    )
    @GetMapping("/search/tags")
    public Page<JobDto> searchByTags(
            @Parameter(description = "List of tags to filter by") @RequestParam List<String> tags,
            @PageableDefault(size = 10) Pageable pageable
    ) {

        Pageable safePageable = PageRequest.of(
                pageable.getPageNumber(),
                pageable.getPageSize(),
                pageable.getSort()
        );
        return jobService.searchByTags(tags, safePageable);
    }
}