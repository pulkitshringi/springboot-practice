// com/pulkit/postbackend/repo/JobRepo.java
package com.pulkit.postbackend.repo;

import com.pulkit.postbackend.model.Job;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Data layer: the only class that reads or writes the stored jobs.
 * <p>
 * Jobs are kept in memory for now. When a database is added later,
 * only this class needs to change; the service and controller stay the same.
 */
@Repository
public class JobRepo {

    // In-memory storage (lost when the app restarts), starting with 5 mock jobs.
    // CopyOnWriteArrayList is thread-safe: the web server handles requests on several threads.
    private final List<Job> jobList = new CopyOnWriteArrayList<>(List.of(
            new Job(1, "Java Developer",
                    "Build and maintain REST APIs with Spring Boot",
                    2, List.of("Java", "Spring Boot", "MySQL")),
            new Job(2, "Frontend Developer",
                    "Create responsive user interfaces in React",
                    1, List.of("JavaScript", "React", "CSS")),
            new Job(3, "Full Stack Developer",
                    "Work on both the React frontend and the Spring Boot backend",
                    3, List.of("Java", "Spring Boot", "React", "TypeScript")),
            new Job(4, "DevOps Engineer",
                    "Set up CI/CD pipelines and manage cloud deployments",
                    4, List.of("Docker", "Kubernetes", "AWS", "Jenkins")),
            new Job(5, "Data Analyst",
                    "Analyse business data and build dashboards",
                    2, List.of("Python", "SQL", "Power BI"))
    ));

    /**
     * Returns all jobs as a read-only copy, so callers can't add or remove
     * jobs without going through this class.
     */
    public List<Job> getJobList() {
        return List.copyOf(jobList);
    }

    /** Stores a new job. The caller is responsible for giving it a unique jobId. */
    public void addJob(Job job) {
        jobList.add(job);
    }

    /**
     * Finds the job with the given id.
     *
     * @return the matching job, or {@code null} if no job has that id
     */
    public Job getJob(int id) {
        for(Job job: jobList){
            if(job.getJobId()==id) return job;
        }
        return null;
    }

    public void updateFullPost(int id, Job job) {
        for(Job job1: jobList){
            if(job1.getJobId()==id){
                job.setJobId(id);                        // the URL decides the id, not the request body
                jobList.set(jobList.indexOf(job1), job); // replace the old job with the new one
                return;                                  // ids are unique, so stop searching
            }
        }
    }

    /**
     * Changes only the fields that are not null in {@code updates}; every other field keeps its value.
     * The id is never changed. Does nothing if no job has that id.
     */
    public void patchJob(int id, Job updates) {
        for(Job job1: jobList){
            if(job1.getJobId()==id){
                if (updates.getJobProfile() != null)       job1.setJobProfile(updates.getJobProfile());
                if (updates.getJobDescription() != null)   job1.setJobDescription(updates.getJobDescription());
                if (updates.getJobReqExperience() != null) job1.setJobReqExperience(updates.getJobReqExperience());
                if (updates.getJobStack() != null)         job1.setJobStack(updates.getJobStack());
                return; // ids are unique, so stop searching
            }
        }
    }

    public void deleteJob(int id) {
        for(Job job: jobList){
            if(job.getJobId()==id){
                jobList.remove(job);
            }
        }
    }
}
