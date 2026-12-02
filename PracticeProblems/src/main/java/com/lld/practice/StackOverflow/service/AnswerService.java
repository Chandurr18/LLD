package com.lld.practice.StackOverflow.service;

import com.lld.practice.StackOverflow.enums.VoteType;
import com.lld.practice.StackOverflow.exception.DuplicateVoteException;
import com.lld.practice.StackOverflow.exception.QuestionNotFoundException;
import com.lld.practice.StackOverflow.model.Answer;
import com.lld.practice.StackOverflow.model.Question;
import com.lld.practice.StackOverflow.model.User;
import com.lld.practice.StackOverflow.repository.AnswerRepository;
import com.lld.practice.StackOverflow.repository.QuestionRepository;
import lombok.AllArgsConstructor;

import java.util.List;

@AllArgsConstructor
public class AnswerService {
    private final AnswerRepository answerRepository;
    private final QuestionRepository questionRepository;

    public Answer postAnswer(String id, String questionId, User user, String content) throws QuestionNotFoundException {
        Question question = questionRepository.getQuestionById(questionId);
        if(question == null){
            throw new QuestionNotFoundException("QuestionId not found: " + questionId);
        }
        return answerRepository.createAnswer(id, questionId, user, content);
    }

    public List<Answer> getAnswersByUser(String userId){
        return answerRepository.getAnswersByUser(userId);
    }

    public void voteAnswer(String answerId, User user, VoteType type) throws DuplicateVoteException {
        answerRepository.voteAnswer(answerId, user, type);
    }

    public void commentAnswer(String answerId, User user, String content){
        answerRepository.commentAnswer(answerId, user, content);
    }

    public Answer getAnswerById(String answerId){
        return answerRepository.getAnswerById(answerId);
    }
}
