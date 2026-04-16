package org.example.jobscraperapi.dto;

public class JobDto {

    private Long id;
    private String title;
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