package com.example.githubreport.controller;

import com.example.githubreport.service.GitHubServices;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

@RestController
public class ReportController {

	  private final GitHubServices gitHubService;

	    public ReportController(GitHubServices gitHubService) {
	        this.gitHubService = gitHubService;
	    }

	    @GetMapping("/api/access-report")
	    public Map<String, List<String>> getReport() {
	        return gitHubService.generateAccessReport();
	    }
	}