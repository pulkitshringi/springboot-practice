// com/pulkit/postbackend/service/JobService.java
package com.pulkit.postbackend.service;

import com.pulkit.postbackend.model.Job;
import com.pulkit.postbackend.repo.JobRepo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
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

    /* load initial data for our database */
    public void loadDemoData(){
         List<Job> jobList = new ArrayList<>(List.of(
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
        repo.saveAll(jobList);
    }

    /** Returns all jobs (read-only list). */
    public List<Job> getAllJobs() {
        return repo.findAll();
    }

    /** Saves a new job. */
    public void addJob(Job job) {
        repo.save(job);
    }

    /**
     * Returns the job with the given id.
     *
     * @return the matching job, or {@code null} if no job has that id
     */
    public Job getJob(int id) {
        return repo.findById(id).orElse(new Job());
    }

    public void updateFullPost(Job job) {
        repo.save(job);
    }

    /**
     * Changes only the fields that are not null in {@code updates}; every other field keeps its value.
     * Does nothing if no job has that id.
     */
    public void patchJob(Job updates) {
        repo.save(updates);
    }

    public void deleteJob(int id) {
        repo.deleteById(id);
    }

    public List<Job> searchResult(String searchQuery) {
        return repo.findByJobDescriptionContainingOrJobProfileContaining(searchQuery, searchQuery);
    }
}











