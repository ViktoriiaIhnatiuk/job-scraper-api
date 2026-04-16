package org.example.jobscraperapi.service;

import org.example.jobscraperapi.dto.JobDto;
import org.example.jobscraperapi.exception.NotFoundException;
import org.example.jobscraperapi.mapper.JobMapper;
import org.example.jobscraperapi.model.Job;
import org.example.jobscraperapi.repository.JobRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class JobService {

    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public Page<JobDto> getAllJobs(Pageable pageable) {
        return jobRepository.findAll(pageable)
                .map(JobMapper::toDto);
    }

    public JobDto getJobById(Long id) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Job not found: " + id));

        return JobMapper.toDto(job);
    }

    public JobDto createJob(JobDto dto) {
        Job saved = jobRepository.save(JobMapper.toEntity(dto));
        return JobMapper.toDto(saved);
    }

    public void deleteJob(Long id) {
        if (!jobRepository.existsById(id)) {
            throw new NotFoundException("Job not found: " + id);
        }
        jobRepository.deleteById(id);
    }

    public Page<JobDto> searchJobByTitle(String title, Pageable pageable) {
        return jobRepository.findByTitleContainingIgnoreCase(title, pageable)
                .map(JobMapper::toDto);
    }

    public Page<JobDto> searchJobByCompany(String company, Pageable pageable) {
        return jobRepository.findByCompanyContainingIgnoreCase(company, pageable)
                .map(JobMapper::toDto);
    }
}