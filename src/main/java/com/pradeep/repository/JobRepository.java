
package com.pradeep.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pradeep.entity.Job;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {
	List<Job> findByTitleContaining(String keyword);

	List<Job> findByPostedById(Long recruiterId);
}
