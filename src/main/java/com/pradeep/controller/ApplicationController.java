package com.pradeep.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.pradeep.entity.Application;
import com.pradeep.service.ApplicationService;

@RestController
@RequestMapping("/applications")
public class ApplicationController {

	private final ApplicationService applicationService;

	public ApplicationController(ApplicationService applicationService) {
		this.applicationService = applicationService;
	}

	// Candidate applies for a job
	@PreAuthorize("hasAuthority('CANDIDATE')")
	@PostMapping("/apply/{jobId}")
	public Application applyJob(@PathVariable Long jobId, @RequestParam Long userId) {
		return applicationService.applyJob(userId, jobId);
	}

	// Candidate can view their own applications
	@PreAuthorize("hasAuthority('CANDIDATE')")
	@GetMapping("/user/{userId}")
	public List<Application> getApplicationsByUser(@PathVariable Long userId) {
		return applicationService.getApplicationsByUser(userId);
	}

	// Recruiter can see applications for their posted job
	@PreAuthorize("hasAuthority('RECRUITER')")
	@GetMapping("/job/{jobId}")
	public List<Application> getApplicationsByJob(@PathVariable Long jobId) {
		return applicationService.getApplicationsByJob(jobId);
	}
}
