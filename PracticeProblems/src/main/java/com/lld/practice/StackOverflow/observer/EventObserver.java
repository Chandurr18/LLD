package com.lld.practice.StackOverflow.observer;

import com.lld.practice.StackOverflow.model.Answer;
import com.lld.practice.StackOverflow.model.Event;
import com.lld.practice.StackOverflow.model.Question;

public interface EventObserver {
    void onAnswerEventPublished(Event event, Answer answer);
    void onQuestionEventPublished(Event event, Question question);
}
