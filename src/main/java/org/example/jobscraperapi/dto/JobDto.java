package org.example.jobscraperapi.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Job vacancy data transfer object")
public class JobDto {

    private Long id;

    @NotBlank(message = "Title is required")
    @Schema(example = "Executive Assistant")
    private String title;

    @NotBlank(message = "Company name is required")
    @Schema(example = "Axiom AI")
    private String company;

    @Schema(example = "San Francisco, CA, USA")
    private String location;

    @Schema(example = "https://jobs.ashbyhq.com/...")
    private String link;

    private String description;

    @Schema(example = "[\"SaaS\", \"Cleantech\"]")
    private List<String> tags;
}