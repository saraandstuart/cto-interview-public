package com.citi.cto.ctointerviewpublic.client;

import com.citi.cto.ctointerviewpublic.HttpClient;
import com.citi.cto.ctointerviewpublic.model.jira.JiraResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class JiraClient implements IJiraClient {

    private final HttpClient httpClient;
    private final String jiraUrl;

    @Autowired
    public JiraClient(HttpClient httpClient, @Value("${jira.url}") String jiraUrl) {
        this.httpClient = httpClient;
        this.jiraUrl = jiraUrl;
    }

    @Override
    public JiraResponse getById(String jiraId) {
        return httpClient.get(jiraUrl + "/" + jiraId, JiraResponse.class);
    }
}
