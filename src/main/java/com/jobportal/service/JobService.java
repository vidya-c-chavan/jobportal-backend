package com.jobportal.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jobportal.model.Job;
import com.jobportal.repository.JobRepository;

@Service
public class JobService {

    @Autowired
    private JobRepository repo;

    public List<Job> getAllJobs() {
        return repo.findAll();
    }

    public Job saveJob(Job job) {
        return repo.save(job);
    }

    public void deleteJob(Long id) {
        repo.deleteById(id);
    }

    public Job updateJob(Long id, Job jobDetails) {
        Job job = repo.findById(id).orElseThrow();

        job.setTitle(jobDetails.getTitle());
        job.setCompany(jobDetails.getCompany());
        job.setLocation(jobDetails.getLocation());
        job.setSalary(jobDetails.getSalary());

        return repo.save(job);
    }
}