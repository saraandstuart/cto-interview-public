package com.citi.cto.ctointerviewpublic.service;

import com.citi.cto.ctointerviewpublic.client.IJiraClient;
import com.citi.cto.ctointerviewpublic.client.IRepoClientFactory;
import com.citi.cto.ctointerviewpublic.converter.CommentToRepoJiraItemConverter;
import com.citi.cto.ctointerviewpublic.model.Comment;
import com.citi.cto.ctointerviewpublic.model.RepoJiraItem;
import com.citi.cto.ctointerviewpublic.model.RepoJiraResponse;
import com.citi.cto.ctointerviewpublic.model.RepoType;
import com.citi.cto.ctointerviewpublic.model.jira.JiraResponse;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
class RepoJiraService implements IRepoJiraService {

    private final IRepoClientFactory repoClientFactory;
    private final Function<Comment, RepoJiraItem> commentToRepoJiraItemConverter;
    private final IJiraClient jiraClient;

    @Autowired
    public RepoJiraService(IRepoClientFactory repoClientFactory, IJiraClient jiraClient) {
        this(
            repoClientFactory,
            new CommentToRepoJiraItemConverter(),
            jiraClient
        );
    }

    public RepoJiraService(
        IRepoClientFactory repoClientFactory,
        Function<Comment, RepoJiraItem> commentToRepoJiraItemConverter,
        IJiraClient jiraClient
    ) {
        this.repoClientFactory = repoClientFactory;
        this.commentToRepoJiraItemConverter = commentToRepoJiraItemConverter;
        this.jiraClient = jiraClient;
    }

    @Override
    public RepoJiraResponse getEnrichedRepoJiraData(RepoType type, String from, String to) {
        // Call GitClient given from, to
        var comments = repoClientFactory.getRepoClient(type).getCommits(from, to);

        // parse response, cycle through comments, extract JIRA ticket Ids (substring before : colon) to list
        var repoJiraItemsMissingJiraComments = comments.stream().map(commentToRepoJiraItemConverter).toList();

        // call JiraClient with list of ticket Ids - collect comments as list per id
        // TODO - it would be better to make one call for multiple jiraIds
        var jiraResponses = repoJiraItemsMissingJiraComments.stream()
            .map(item -> jiraClient.getById(item.jiraId()))
            .filter(java.util.Objects::nonNull)
            .toList();

        var jiraResponsesMap = jiraResponses.stream().collect(Collectors.toMap(JiraResponse::getJiraId, Function.identity()));

        // Add jira ticketId, git commit hash and Jira comment list to result object.
        var result = repoJiraItemsMissingJiraComments.stream().map(item -> {
                var matchingJiraResponse = jiraResponsesMap.get(item.jiraId());
                return (matchingJiraResponse != null) ? new RepoJiraItem(item.jiraId(), item.commitHash(), matchingJiraResponse.getComment()) : null;
            })
            .filter(Objects::nonNull)
            .toList();

        return new RepoJiraResponse(result);
    }
}
