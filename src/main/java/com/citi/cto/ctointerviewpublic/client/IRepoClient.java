package com.citi.cto.ctointerviewpublic.client;

import com.citi.cto.ctointerviewpublic.model.Comment;
import com.citi.cto.ctointerviewpublic.model.RepoType;
import java.util.List;

public interface IRepoClient {
    List<Comment> getCommits(String from, String to);
}
