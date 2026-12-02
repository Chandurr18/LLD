package com.lld.practice.StackOverflow.strategy;

import com.lld.practice.StackOverflow.model.Question;
import lombok.AllArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

public class KeywordSearchStrategy implements SearchStrategy{
    private final String keyword;

    public KeywordSearchStrategy(String keyword){
        this.keyword = keyword.toLowerCase();
    }

    @Override
    public List<Question> filter(List<Question> questions) {
        return questions.stream()
                .filter(q -> q.getTitle().toLowerCase().contains(keyword) ||
                        q.getContent().toLowerCase().contains(keyword))
                .collect(Collectors.toList());
    }
}
