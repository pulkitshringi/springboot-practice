package com.pulkit.job;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class JobController {
    List<Job> jobList = new ArrayList<>();
    @RequestMapping("/")
    public String home(){
        return "index";
    };
    @RequestMapping("/jobs")
    public String allJobs(Model model){
        model.addAttribute("jobList", jobList);
        return "allJobs";
    };

    @RequestMapping("/addjob")
    public String addJob(){
        return "addJob";
    }
    @RequestMapping("/add")
    public String add(@ModelAttribute Job job){
        jobList.add(job);
        return "index";
    }
}
