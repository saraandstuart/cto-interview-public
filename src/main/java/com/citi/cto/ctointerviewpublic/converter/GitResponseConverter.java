package com.citi.cto.ctointerviewpublic.converter;

import com.citi.cto.ctointerviewpublic.model.Comment;
import com.citi.cto.ctointerviewpublic.model.git.GitResponse;
import java.util.List;
import java.util.function.Function;

public class GitResponseConverter implements Function<GitResponse, List<Comment>> {
    @Override
    public List<Comment> apply(GitResponse input) {
        return List.copyOf(input.getComments());
    }
}
