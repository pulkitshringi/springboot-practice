// com/pulkit/postbackend/service/JobService.java
package com.pulkit.postbackend.service;

import com.pulkit.postbackend.model.Job;
import com.pulkit.postbackend.repo.JobRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    private final JobRepo repo;

    // Constructor injection: with a single constructor, Spring injects JobRepo automatically
    public JobService(JobRepo repo) {
        this.repo = repo;
    }

    public List<Job> getAllJobs() {
        return repo.getJobList();
    }

    public void addJob(Job job) {
        repo.addJob(job);
    }
}
