package com.jobportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.jobportal.model.Application;

public interface ApplicationRepository extends JpaRepository<Application, Long> {

}