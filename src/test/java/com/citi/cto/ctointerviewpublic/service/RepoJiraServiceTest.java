package com.citi.cto.ctointerviewpublic.service;

import com.citi.cto.ctointerviewpublic.client.IJiraClient;
import com.citi.cto.ctointerviewpublic.client.IRepoClient;
import com.citi.cto.ctointerviewpublic.client.IRepoClientFactory;
import com.citi.cto.ctointerviewpublic.model.Comment;
import com.citi.cto.ctointerviewpublic.model.RepoJiraItem;
import com.citi.cto.ctointerviewpublic.model.RepoJiraResponse;
import com.citi.cto.ctointerviewpublic.model.RepoType;
import com.citi.cto.ctointerviewpublic.model.jira.JiraResponse;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class RepoJiraServiceTest {

    private IRepoClientFactory repoClientFactory;
    private IRepoClient repoClient;
    private IJiraClient jiraClient;
    private RepoJiraService sut;

    @BeforeEach
    void setUp() {
        repoClientFactory = mock(IRepoClientFactory.class);
        repoClient = mock(IRepoClient.class);
        jiraClient = mock(IJiraClient.class);

        sut = new RepoJiraService(repoClientFactory, jiraClient);
    }

    @Test
    void shouldReturnEnrichedRepoJiraData() {
        // Given
        var from = "12345678";
        var to = "87654321";
        var repoType = RepoType.GIT;
        var commitHash = "12345678";
        var jiraId = "ROD-123";
        var commitComment = new Comment(commitHash, jiraId + ": I firstly did such and such");
        var jiraComment = "Hello World";
        var expectedJiraResponse = new JiraResponse(jiraId, List.of(jiraComment));
        var expectedRepoJiraItem = new RepoJiraItem(jiraId, commitHash, List.of(jiraComment));

        when(repoClientFactory.getRepoClient(repoType)).thenReturn(repoClient);
        when(repoClient.getCommits(from, to)).thenReturn(List.of(commitComment));
        when(jiraClient.getById(jiraId)).thenReturn(expectedJiraResponse);

        // When
        var actualResponse = sut.getEnrichedRepoJiraData(repoType, from, to);

        // Then
        var expectedResponse = new RepoJiraResponse(List.of(expectedRepoJiraItem));
        assertEquals(expectedResponse, actualResponse);
    }

    @Test
    void shouldReturnEmptyResponseWhenNoJiraDataFound() {
        // Given
        var from = "12345678";
        var to = "87654321";
        var repoType = RepoType.GIT;
        var commitHash = "12345678";
        var jiraId = "ROD-123";
        var commitComment = new Comment(commitHash, jiraId + ": I firstly did such and such");

        when(repoClientFactory.getRepoClient(repoType)).thenReturn(repoClient);
        when(repoClient.getCommits(from, to)).thenReturn(List.of(commitComment));
        when(jiraClient.getById(jiraId)).thenReturn(null);

        // When
        var actualResponse = sut.getEnrichedRepoJiraData(repoType, from, to);

        // Then
        var expectedResponse = new RepoJiraResponse(Collections.emptyList());
        assertEquals(expectedResponse, actualResponse);
    }
}
