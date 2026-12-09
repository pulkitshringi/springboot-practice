// com/pulkit/postbackend/controller/JobController.java
package com.pulkit.postbackend.controller;
import com.pulkit.postbackend.model.Job;
import com.pulkit.postbackend.service.JobService;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Web layer: the REST API that the React app calls.
 * <p>
 * It only maps HTTP requests to service methods; it holds no business logic.
 * {@code @RestController} turns each return value into JSON.
 * {@code @CrossOrigin} lets the React dev server (port 3000) call this API (port 8080).
 */
@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class JobController {
    @Autowired
    JobService jobService;

    /** GET /jobs : returns every job as a JSON array. */
    @GetMapping("/jobs") // use nouns (good naming conventions)
    public List<Job> getAllJobs(){
        return jobService.getAllJobs();
    };

    /**
     * GET /jobs/{id} : returns one job, for example /jobs/3.
     * {@code @PathVariable} reads the {id} part of the URL.
     * If no job has that id, the response is empty (status 200).
     */
    @GetMapping("/jobs/{id}")
    public Job getJob(@PathVariable int id){
        return jobService.getJob(id);
    };

    /**
     * POST /jobs : adds a new job.
     * {@code @RequestBody} turns the JSON in the request body into a Job object.
     */
    @PostMapping("/jobs")
    public void addJob(@RequestBody Job job){
        jobService.addJob(job);
    }

    @PutMapping("/jobs/{id}")
    public void updateFullPost(@RequestBody Job job, @PathVariable int id){
        jobService.updateFullPost(id, job);
    }

    /**
     * PATCH /jobs/{id} : changes only the fields sent in the body, for example
     * {@code {"jobReqExperience": 5}}. Fields that are not sent arrive as null and are left unchanged.
     */
    @PatchMapping("/jobs/{id}")
    public void patchJob(@PathVariable int id, @RequestBody Job updates){
        jobService.patchJob(id, updates);
    }

    @DeleteMapping("/jobs/{id}")
    public void deleteJob(@PathVariable int id){
        jobService.deleteJob(id);
    }
}


