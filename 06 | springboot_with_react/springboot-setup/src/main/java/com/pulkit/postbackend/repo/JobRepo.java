// com/pulkit/postbackend/repo/JobRepo.java
package com.pulkit.postbackend.repo;

import com.pulkit.postbackend.model.Job;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Repository
public class JobRepo {

    // In-memory storage (lost when the app restarts).
    // CopyOnWriteArrayList is thread-safe: the web server handles requests on several threads.
    private final List<Job> jobList = new CopyOnWriteArrayList<>();

    // Returns a read-only copy, so callers can't change the stored list directly
    public List<Job> getJobList() {
        return List.copyOf(jobList);
    }

    public void addJob(Job job) {
        jobList.add(job);
    }
}
