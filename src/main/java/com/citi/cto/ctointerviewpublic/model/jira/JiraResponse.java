package com.citi.cto.ctointerviewpublic.model.jira;

import java.util.List;
import lombok.Data;

@Data
public class JiraResponse {
    private final String jiraId;
    private final List<String> comment;
}
