// com/pulkit/job/repo/JobRepo.java
package com.pulkit.job.repo;

import com.pulkit.job.model.Job;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class JobRepo {

    // In-memory storage (lost when the app restarts)
    private final List<Job> jobList = new ArrayList<>();

    public List<Job> getJobList() {
        return jobList;
    }

    public void addJob(Job job) {
        jobList.add(job);
    }
}
