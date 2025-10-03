package com.citi.cto.ctointerviewpublic.service;

import com.citi.cto.ctointerviewpublic.model.RepoJiraResponse;
import com.citi.cto.ctointerviewpublic.model.RepoType;

public interface IRepoJiraService {
    RepoJiraResponse getEnrichedRepoJiraData(RepoType type, String from, String to);
}
