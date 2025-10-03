package com.citi.cto.ctointerviewpublic.converter;

import com.citi.cto.ctointerviewpublic.model.Comment;
import com.citi.cto.ctointerviewpublic.model.RepoJiraItem;
import java.util.Collections;
import java.util.function.Function;

public class CommentToRepoJiraItemConverter implements Function<Comment, RepoJiraItem> {

    @Override
    public RepoJiraItem apply(Comment input) {
        var comment = input.comment();
        var jiraId = comment.substring(0, comment.indexOf(":")).trim();

        return new RepoJiraItem(
            jiraId,
            input.commit(),
            Collections.emptyList()
        );
    }
}
