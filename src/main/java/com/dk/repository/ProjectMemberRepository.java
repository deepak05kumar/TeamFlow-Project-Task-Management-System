package com.dk.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dk.entity.Project;
import com.dk.entity.ProjectMember;
import com.dk.entity.User;

public interface ProjectMemberRepository extends JpaRepository<ProjectMember, Long> {

	Optional<ProjectMember> findByProjectAndUser(Project project, User user);

	List<ProjectMember> findByProject(Project project);

	List<ProjectMember> findByUser(User user);

	boolean existsByProjectAndUser(Project project, User user);
	
	long countByProject(Project project);
	
	long countByUser(User user);
}
