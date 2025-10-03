package com.citi.cto.ctointerviewpublic;

import com.citi.cto.ctointerviewpublic.model.RepoJiraResponse;
import com.citi.cto.ctointerviewpublic.model.RepoType;
import com.citi.cto.ctointerviewpublic.service.IRepoJiraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class RepoJiraIntegrationController {

    private final IRepoJiraService repoJiraService;

    @Autowired
    public RepoJiraIntegrationController(IRepoJiraService repoJiraService) {
        this.repoJiraService = repoJiraService;
    }

    @GetMapping("/jira/integration")
    @Cacheable(value = "jiraCommitResults")
    public ResponseEntity<RepoJiraResponse> getJiraCommitResults(
        @RequestParam("type") RepoType type,
        @RequestParam("commitHashFrom") String commitHashFrom,
        @RequestParam("commitHashTo") String commitHashTo
    ) {
        var result = repoJiraService.getEnrichedRepoJiraData(type, commitHashFrom, commitHashTo);
        return ResponseEntity.ok(result);
    }
}
