package org.example.jobscraperapi.mapper;

import org.example.jobscraperapi.dto.JobDto;
import org.example.jobscraperapi.model.Job;

public class JobMapper {

    public static JobDto toDto(Job job) {
        return new JobDto(
                job.getId(),
                job.getTitle(),
                job.getCompany()
        );
    }

    public static Job toEntity(JobDto dto) {
        Job job = new Job();
        job.setId(dto.getId());
        job.setTitle(dto.getTitle());
        job.setCompany(dto.getCompany());
        return job;
    }
}