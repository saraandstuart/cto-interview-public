package com.citi.cto.ctointerviewpublic.model.bitbucket;

import com.citi.cto.ctointerviewpublic.model.Comment;
import java.util.List;
import lombok.Data;

@Data
public class BitBucketResponse {
    private List<Comment> bitBucket;
}
