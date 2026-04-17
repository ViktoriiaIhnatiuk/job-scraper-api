package org.example.jobscraperapi.mapper;

import org.example.jobscraperapi.dto.JobDto;
import org.example.jobscraperapi.model.Job;
import org.springframework.stereotype.Component;

@Component
public class JobMapper {

    public JobDto toDto(Job entity) {
        if (entity == null) return null;

        return JobDto.builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .company(entity.getCompany())
                .location(entity.getLocation())
                .link(entity.getLink())
                .description(entity.getDescription())
                .tags(entity.getTags())
                .build();
    }

    public Job toEntity(JobDto dto) {
        if (dto == null) return null;

        return Job.builder()
                .id(dto.getId())
                .title(dto.getTitle())
                .company(dto.getCompany())
                .location(dto.getLocation())
                .link(dto.getLink())
                .description(dto.getDescription())
                .tags(dto.getTags())
                .build();
    }
}