package com.pradeep.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.pradeep.entity.Job;
import com.pradeep.repository.JobRepository;

@Service
public class JobService {

	private final JobRepository jobRepository;

	public JobService(JobRepository jobRepository) {
		this.jobRepository = jobRepository;
	}

	// Create / Post a new job
	public Job postJob(Job job) {
		return jobRepository.save(job);
	}

	// Update a job
	public Job updateJob(Long jobId, Job jobDetails) {
		Optional<Job> optionalJob = jobRepository.findById(jobId);
		if (optionalJob.isPresent()) {
			Job job = optionalJob.get();
			job.setTitle(jobDetails.getTitle());
			job.setDescription(jobDetails.getDescription());
			job.setLocation(jobDetails.getLocation());
			job.setCompany(jobDetails.getCompany());
			return jobRepository.save(job);
		} else {
			throw new RuntimeException("Job not found with id: " + jobId);
		}
	}

	// Delete a job
	public void deleteJob(Long jobId) {
		jobRepository.deleteById(jobId);
	}

	// Get all jobs
	public List<Job> getAllJobs() {
		return jobRepository.findAll();
	}

	// Get jobs by recruiter
	public List<Job> getJobsByRecruiter(Long recruiterId) {
		return jobRepository.findByPostedById(recruiterId);
	}

	// Get jobs by keyword (search)
	public List<Job> searchJobs(String keyword) {
		return jobRepository.findByTitleContaining(keyword);
	}
}
