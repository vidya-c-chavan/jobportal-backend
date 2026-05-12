package com.jobportal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.jobportal.model.Job;
import com.jobportal.service.JobService;

@RestController
@CrossOrigin("*")
@RequestMapping("/jobs")
public class JobController {

    @Autowired
    private JobService service;

    @GetMapping
    public List<Job> getAllJobs() {
        return service.getAllJobs();
    }

    @PostMapping
    public Job addJob(@RequestBody Job job) {
        return service.saveJob(job);
    }

    @DeleteMapping("/{id}")
    public void deleteJob(@PathVariable Long id) {
        service.deleteJob(id);
    }

    @PutMapping("/{id}")
    public Job updateJob(@PathVariable Long id, @RequestBody Job job) {
        return service.updateJob(id, job);
    }
}