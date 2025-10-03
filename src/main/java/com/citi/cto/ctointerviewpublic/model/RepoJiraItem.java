package com.citi.cto.ctointerviewpublic.model;

import java.util.List;

public record RepoJiraItem(String jiraId, String commitHash, List<String> jiraComments) {
}
