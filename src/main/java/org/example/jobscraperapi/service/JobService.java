package org.example.jobscraperapi.service;

import org.example.jobscraperapi.dto.JobDto;
import org.example.jobscraperapi.mapper.JobMapper;
import org.example.jobscraperapi.model.Job;
import org.example.jobscraperapi.repository.JobRepository;
import org.springframework.stereotype.Service;

import java.util.List;

import static java.util.stream.Collectors.toList;

@Service
public class JobService {

    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public List<JobDto> getAllJobs() {
        return jobRepository.findAll()
                .stream()
                .map(JobMapper::toDto)
                .collect(toList());
    }

    public JobDto getJobById(Long id) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        return JobMapper.toDto(job);
    }

    public JobDto createJob(JobDto dto) {
        Job saved = jobRepository.save(JobMapper.toEntity(dto));
        return JobMapper.toDto(saved);
    }

    public void deleteJob(Long id) {
        jobRepository.deleteById(id);
    }
}