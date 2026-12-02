package com.lld.practice.StackOverflow.enums;

import lombok.Getter;

public enum VoteType {
    UPVOTE(1),
    DOWNVOTE(-1);

    @Getter
    private final int val;
    VoteType(int val){
        this.val = val;
    }
}
