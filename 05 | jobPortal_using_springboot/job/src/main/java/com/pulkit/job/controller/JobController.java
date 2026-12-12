// com/pulkit/job/controller/JobController.java
package com.pulkit.job.controller;

import com.pulkit.job.model.Job;
import com.pulkit.job.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class JobController {

    @Autowired
    JobService jobService;

    @GetMapping({"/", "home"})
    public String home(){
        return "index";
    };

    @GetMapping("/jobs")
    public String allJobs(Model model){
        List<Job> jobList = jobService.getAllJobs();
        model.addAttribute("jobList", jobList);
        return "allJobs";
    };

    @GetMapping("/addjob")
    public String addJob(){
        return "addJob";
    }
    @PostMapping("/add")
    public String add(@ModelAttribute Job job){
        jobService.AddJob(job);
        return "index";
    }
}
