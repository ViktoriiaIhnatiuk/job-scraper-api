package org.example.jobscraperapi.repository;

import org.example.jobscraperapi.model.Job;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {

    Optional<Job> findByExternalId(String externalId);

    Page<Job> findByTitleContainingIgnoreCase(String title, Pageable pageable);
    Page<Job> findByCompanyContainingIgnoreCase(String company, Pageable pageable);
    @Query("SELECT DISTINCT j FROM Job j JOIN j.tags t WHERE t IN :tags")
    Page<Job> findDistinctByTagsIn(List<String> tags, Pageable pageable);
}