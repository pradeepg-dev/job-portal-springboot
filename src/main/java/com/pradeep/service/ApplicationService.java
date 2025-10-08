package com.pradeep.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.pradeep.entity.Application;
import com.pradeep.entity.Job;
import com.pradeep.entity.User;
import com.pradeep.repository.ApplicationRepository;
import com.pradeep.repository.JobRepository;
import com.pradeep.repository.UserRepository;

@Service
public class ApplicationService {

	private final ApplicationRepository applicationRepository;
	private final UserRepository userRepository;
	private final JobRepository jobRepository;

	public ApplicationService(ApplicationRepository applicationRepository, UserRepository userRepository,
			JobRepository jobRepository) {
		this.applicationRepository = applicationRepository;
		this.userRepository = userRepository;
		this.jobRepository = jobRepository;
	}

	// Apply for a job
	public Application applyJob(Long userId, Long jobId) {
		Optional<User> userOpt = userRepository.findById(userId);
		Optional<Job> jobOpt = jobRepository.findById(jobId);

		if (userOpt.isEmpty()) {
			throw new RuntimeException("Candidate not found with id: " + userId);
		}
		if (jobOpt.isEmpty()) {
			throw new RuntimeException("Job not found with id: " + jobId);
		}

		Application application = new Application();
		application.setUser(userOpt.get());
		application.setJob(jobOpt.get());
		application.setStatus("APPLIED");
//        application.setAppliedDate(LocalDate.now());

		return applicationRepository.save(application);
	}

	// Get all applications by candidate
	public List<Application> getApplicationsByUser(Long userId) {
		return applicationRepository.findByUserId(userId);
	}

	// Get all applications for a job
	public List<Application> getApplicationsByJob(Long jobId) {
		return applicationRepository.findByJobId(jobId);
	}
}
