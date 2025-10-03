package com.citi.cto.ctointerviewpublic.client;

import com.citi.cto.ctointerviewpublic.model.RepoType;

public interface IRepoClientFactory {
    IRepoClient getRepoClient(RepoType repoType);
}
