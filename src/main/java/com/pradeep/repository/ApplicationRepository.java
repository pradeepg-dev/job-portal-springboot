package com.pradeep.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pradeep.entity.Application;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {
	List<Application> findByUserId(Long candidateId);

	List<Application> findByJobId(Long jobId);
}