package com.citi.cto.ctointerviewpublic.converter;

import com.citi.cto.ctointerviewpublic.model.Comment;
import com.citi.cto.ctointerviewpublic.model.bitbucket.BitBucketResponse;
import java.util.List;
import java.util.function.Function;

public class BitBucketResponseConverter implements Function<BitBucketResponse, List<Comment>> {
    @Override
    public List<Comment> apply(BitBucketResponse input) {
        return List.copyOf(input.getBitBucket());
    }
}
