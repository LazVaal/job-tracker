package com.lazvaal.jobtracker;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class JobApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String company;
    private String jobTitle;

    @Enumerated(EnumType.STRING)
    private ApplicationStatus status;

    private LocalDate appliedOn;

    protected JobApplication() {
        // required by JPA
    }

    public JobApplication(String company, String jobTitle, ApplicationStatus status, LocalDate appliedOn) {
        update(company, jobTitle, status, appliedOn);
    }

    public void update(String company, String jobTitle, ApplicationStatus status, LocalDate appliedOn) {
        this.company = company;
        this.jobTitle = jobTitle;
        this.status = status == null ? ApplicationStatus.TO_CONTACT : status;
        this.appliedOn = appliedOn;
    }

    public Long getId() {
        return id;
    }

    public String getCompany() {
        return company;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public LocalDate getAppliedOn() {
        return appliedOn;
    }
}
