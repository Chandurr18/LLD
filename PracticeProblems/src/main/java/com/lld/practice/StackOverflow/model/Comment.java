package com.lld.practice.StackOverflow.model;


import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Date;

@Getter
public class Comment {
    private final String content;
    private final User author;
    private final LocalDateTime createdAt;

    public Comment(User author, String content){
        this.author = author;
        this.content = content;
        this.createdAt = LocalDateTime.now();
    }
}
