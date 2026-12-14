package com.lazvaal.jobtracker;


import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class JobApplicationService {

    private final JobApplicationRepository repository;

    public JobApplicationService(JobApplicationRepository repository) {
        this.repository = repository;
    }

    public List<JobApplication> findAll() {
        return repository.findAll();
    }

    public JobApplication findById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Application " + id + " not found"));
    }

    public JobApplication create(JobApplicationRequest request) {
        return repository.save(new JobApplication(
                request.company(), request.jobTitle(), request.status(), request.appliedOn()));
    }

    @Transactional
    public JobApplication update(Long id, JobApplicationRequest request) {
        JobApplication application = findById(id);
        application.update(request.company(), request.jobTitle(), request.status(), request.appliedOn());
        return application;
    }

    public void delete(Long id) {
        repository.delete(findById(id));
    }
}
