package org.ats.controller;

import org.ats.entities.Job;
import org.ats.services.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/jobs")
public class JobController {

    private final JobService jobService;

    @Autowired
    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @GetMapping
    public String findAll(Model model) {
        List<Job> jobs = jobService.findAll();
        model.addAttribute("jobs", jobs);
        return "job_list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("job", new Job());
        return "job_create";
    }

    @PostMapping("/create")
    public String createJob(@ModelAttribute("job") Job job) {
        jobService.createJob(job);
        return "redirect:/jobs";
    }

    @GetMapping("/search")
    public String search(Model model) {
        // Implement later
        return "job_list";
    }
}
