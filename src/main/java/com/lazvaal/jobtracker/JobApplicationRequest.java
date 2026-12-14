package com.lazvaal.jobtracker;

import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

public record JobApplicationRequest(
        @NotBlank(message = "Company is required") String company,
        @NotBlank(message = "Job title is required") String jobTitle,
        ApplicationStatus status,
        LocalDate appliedOn) {
}
