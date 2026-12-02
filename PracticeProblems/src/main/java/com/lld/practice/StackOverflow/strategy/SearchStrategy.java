package com.lld.practice.StackOverflow.strategy;

import com.lld.practice.StackOverflow.model.Question;

import java.util.List;

public interface SearchStrategy {
    public List<Question> filter(List<Question> questions);
}
