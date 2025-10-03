package com.citi.cto.ctointerviewpublic.client;

import com.citi.cto.ctointerviewpublic.HttpClient;
import com.citi.cto.ctointerviewpublic.converter.BitBucketResponseConverter;
import com.citi.cto.ctointerviewpublic.model.Comment;
import com.citi.cto.ctointerviewpublic.model.bitbucket.BitBucketResponse;
import java.util.List;
import java.util.function.Function;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class BitBucketClient implements IRepoClient {
    private final HttpClient httpClient;
    private final String bitbucketUrl;
    private final Function<BitBucketResponse, List<Comment>> converter;

    @Autowired
    public BitBucketClient(
        HttpClient httpClient,
        @Value("${bitbucket.url}") String bitbucketUrl
    ) {
        this(httpClient, bitbucketUrl, new BitBucketResponseConverter());
    }

    public BitBucketClient(
        HttpClient httpClient,
        @Value("${bitbucket.url}") String bitbucketUrl,
        Function<BitBucketResponse, List<Comment>> converter
    ) {
        this.httpClient = httpClient;
        this.bitbucketUrl = bitbucketUrl;
        this.converter = converter;
    }

    @Override
    public List<Comment> getCommits(String from, String to) {
        var gitResponse = httpClient.get(bitbucketUrl + "?from=from&to=to", BitBucketResponse.class);
        return converter.apply(gitResponse);
    }
}
