package com.dk.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dk.entity.Project;
import com.dk.entity.User;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    List<Project> findByCreatedBy(User user);
    
    Optional<Project> findByIdAndCreatedBy(Long id, User createdBy);
}