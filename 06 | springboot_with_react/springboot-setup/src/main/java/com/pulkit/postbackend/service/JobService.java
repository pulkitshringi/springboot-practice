// com/pulkit/postbackend/service/JobService.java
package com.pulkit.postbackend.service;

import com.pulkit.postbackend.model.Job;
import com.pulkit.postbackend.repo.JobRepo;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Business layer: sits between the controller and the repository.
 * <p>
 * Right now each method just passes the call to {@link JobRepo}. Rules such as
 * validation or checking for duplicate ids belong here, not in the controller.
 */
@Service
public class JobService {

    private final JobRepo repo;

    // Constructor injection: Spring passes in the JobRepo bean.
    // @Autowired is optional because this is the only constructor.
    public JobService(JobRepo repo) {
        this.repo = repo;
    }

    /** Returns all jobs (read-only list). */
    public List<Job> getAllJobs() {
        return repo.getJobList();
    }

    /** Saves a new job. */
    public void addJob(Job job) {
        repo.addJob(job);
    }

    /**
     * Returns the job with the given id.
     *
     * @return the matching job, or {@code null} if no job has that id
     */
    public Job getJob(int id) {
        return repo.getJob(id);
    }

    public void updateFullPost(int id, Job job) {
        repo.updateFullPost(id, job);
    }

    /**
     * Changes only the fields that are not null in {@code updates}; every other field keeps its value.
     * Does nothing if no job has that id.
     */
    public void patchJob(int id, Job updates) {
        repo.patchJob(id, updates);
    }

    public void deleteJob(int id) {
        repo.deleteJob(id);
    }
}












