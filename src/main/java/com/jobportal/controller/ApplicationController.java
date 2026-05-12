package com.jobportal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.jobportal.model.Application;
import com.jobportal.service.ApplicationService;

@RestController
@CrossOrigin("*")
@RequestMapping("/applications")
public class ApplicationController {

    @Autowired
    private ApplicationService service;

    @PostMapping
    public Application applyJob(@RequestBody Application app) {
        return service.saveApplication(app);
    }

    @GetMapping
    public List<Application> getAllApplications() {
        return service.getAllApplications();
    }
}