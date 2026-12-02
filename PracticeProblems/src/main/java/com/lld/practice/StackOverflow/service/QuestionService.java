package com.lld.practice.StackOverflow.service;

import com.lld.practice.StackOverflow.enums.VoteType;
import com.lld.practice.StackOverflow.exception.DuplicateVoteException;
import com.lld.practice.StackOverflow.model.Question;
import com.lld.practice.StackOverflow.model.Tag;
import com.lld.practice.StackOverflow.model.User;
import com.lld.practice.StackOverflow.repository.QuestionRepository;
import lombok.AllArgsConstructor;

import java.util.List;
import java.util.Set;

@AllArgsConstructor
public class QuestionService {
    private final QuestionRepository questionRepository;

    public Question postQuestion(String id, User user, String title, String content, Set<Tag> tags){
        return questionRepository.createQuestion(id, user, title, content, tags);
    }

    public List<Question> getQuestionsByUser(String userId){
        return questionRepository.getQuestionsByUser(userId);
    }

    public void voteQuestion(String questionId, User user, VoteType type) throws DuplicateVoteException {
        questionRepository.voteQuestion(questionId, user, type);
    }

    public void commentQuestion(String questionId, User user, String content){
        questionRepository.commentQuestion(questionId, user , content);
    }

    public List<Question> getALlQuestions(){
        return questionRepository.getAllQuestions();
    }

    public Question getQuestionById(String questionId){
        return questionRepository.getQuestionById(questionId);
    }
}
