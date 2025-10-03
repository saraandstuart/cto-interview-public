package com.citi.cto.ctointerviewpublic.client;

import com.citi.cto.ctointerviewpublic.HttpClient;
import com.citi.cto.ctointerviewpublic.converter.BitBucketResponseConverter;
import com.citi.cto.ctointerviewpublic.converter.GitResponseConverter;
import com.citi.cto.ctointerviewpublic.model.RepoType;
import java.util.EnumMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class RepoClientFactory implements IRepoClientFactory {

    private final Map<RepoType, IRepoClient> repoClients;

    @Autowired
    public RepoClientFactory(
        HttpClient httpClient,
        @Value("${git.url}") String gitUrl,
        @Value("${bitbucket.url}") String bitbucketUrl
    ) {
        this.repoClients = new EnumMap<>(RepoType.class);

        repoClients.put(RepoType.GIT, new GitClient(httpClient, gitUrl, new GitResponseConverter()));
        repoClients.put(RepoType.BITBUCKET, new BitBucketClient(httpClient, bitbucketUrl, new BitBucketResponseConverter()));
    }

    @Override
    public IRepoClient getRepoClient(RepoType repoType) {
        return repoClients.get(repoType);
    }
}
