package org.example.jobscraperapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class JobDto {

    private Long id;
    @NotBlank(message = "Title cannot be empty")
    @Size(min = 2, max = 100)
    private String title;
    @NotBlank(message = "Company cannot be empty")
    @Size(min = 2, max = 100)
    private String company;

    public JobDto() {
    }

    public JobDto(Long id, String title, String company) {
        this.id = id;
        this.title = title;
        this.company = company;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCompany() {
        return company;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setCompany(String company) {
        this.company = company;
    }
}