package com.lld.practice.StackOverflow.model;

import com.lld.practice.StackOverflow.enums.VoteType;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class Vote {
    private final User voter;
    private final VoteType type;
    private final LocalDateTime createdAt;

    public Vote(User voter, VoteType type){
        this.voter = voter;
        this.type = type;
        this.createdAt = LocalDateTime.now();
    }
}
