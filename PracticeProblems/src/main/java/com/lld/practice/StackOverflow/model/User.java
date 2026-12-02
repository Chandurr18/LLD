package com.lld.practice.StackOverflow.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.concurrent.atomic.AtomicInteger;

@AllArgsConstructor
public class User {
    @Getter
    private final String id;

    @Getter
    private final String name;

    @Getter
    private final String email;

    private final AtomicInteger reputation =  new AtomicInteger(0);

    public void updateReputation(int change){
        this.reputation.addAndGet(change);
    }

    public int getReputation() {
        return reputation.get();
    }
}
