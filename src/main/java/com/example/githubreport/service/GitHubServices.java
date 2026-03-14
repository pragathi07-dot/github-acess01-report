package com.example.githubreport.service;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class GitHubServices {

    @Value("${github.org}")
    private String org;

    private RestTemplate restTemplate = new RestTemplate();

    public Map<String, List<String>> generateAccessReport() {

        Map<String, List<String>> report = new HashMap<>();

        String repoUrl = "https://api.github.com/orgs/" + org + "/repos";

        List<Map<String,Object>> repos =
                restTemplate.getForObject(repoUrl, List.class);

        if (repos == null) {
            report.put("error", Arrays.asList("No repositories found"));
            return report;
        }

        List<String> repoNames = new ArrayList<>();

        for(Map<String,Object> repo : repos) {
            repoNames.add((String) repo.get("name"));
        }

        report.put("repositories", repoNames);

        return report;
    }
}