package com.jobportal.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jobportal.model.Application;
import com.jobportal.repository.ApplicationRepository;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository repo;

    public Application saveApplication(Application app) {
        return repo.save(app);
    }

    public List<Application> getAllApplications() {
        return repo.findAll();
    }
}