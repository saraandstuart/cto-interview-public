package com.citi.cto.ctointerviewpublic.model.git;

import com.citi.cto.ctointerviewpublic.model.Comment;
import java.util.List;
import lombok.Data;

@Data
public class GitResponse {
    private String id;
    private List<Comment> comments;
}
