package com.citi.cto.ctointerviewpublic.client;

import com.citi.cto.ctointerviewpublic.model.jira.JiraResponse;

public interface IJiraClient {
    JiraResponse getById(String jiraId);
}
