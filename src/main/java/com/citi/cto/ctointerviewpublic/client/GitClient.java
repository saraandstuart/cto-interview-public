package com.citi.cto.ctointerviewpublic.client;

import com.citi.cto.ctointerviewpublic.HttpClient;
import com.citi.cto.ctointerviewpublic.converter.GitResponseConverter;
import com.citi.cto.ctointerviewpublic.model.Comment;
import com.citi.cto.ctointerviewpublic.model.git.GitResponse;
import java.util.List;
import java.util.function.Function;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
class GitClient implements IRepoClient {

    private final HttpClient httpClient;
    private final String gitUrl;
    private final Function<GitResponse, List<Comment>> converter;

    @Autowired
    public GitClient(
        HttpClient httpClient,
        @Value("${git.url}") String gitUrl
    ) {
        this(httpClient, gitUrl, new GitResponseConverter());
    }

    public GitClient(
        HttpClient httpClient,
        @Value("${git.url}") String gitUrl,
        Function<GitResponse, List<Comment>> converter
    ) {
        this.httpClient = httpClient;
        this.gitUrl = gitUrl;
        this.converter = converter;
    }

    @Override
    public List<Comment> getCommits(String from, String to) {
        var gitResponse = httpClient.get(gitUrl + "?from=from&to=to", GitResponse.class);
        return converter.apply(gitResponse);
    }
}
