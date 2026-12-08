// com/pulkit/job/JobController.java
package com.pulkit.job;

import com.pulkit.job.model.Job;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class JobController {
    List<Job> jobList = new ArrayList<>();

    @GetMapping({"/", "home"})
    public String home(){
        return "index";
    };

    @GetMapping("/jobs")
    public String allJobs(Model model){
        model.addAttribute("jobList", jobList);
        return "allJobs";
    };

    @GetMapping("/addjob")
    public String addJob(){
        return "addJob";
    }
    @PostMapping("/add")
    public String add(@ModelAttribute Job job){
        jobList.add(job);
        return "index";
    }
}
