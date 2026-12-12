// com/pulkit/job/service/JobService.java
package com.pulkit.job.service;

import com.pulkit.job.model.Job;
import com.pulkit.job.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {
    @Autowired
    JobRepo repo;

    public List<Job> getAllJobs(){
       return repo.getJobList();
    };

    public void AddJob(Job job){
        repo.addJob(job);
}
}
