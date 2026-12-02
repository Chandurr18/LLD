package com.lld.practice.StackOverflow;

import com.lld.practice.StackOverflow.enums.VoteType;
import com.lld.practice.StackOverflow.exception.DuplicateVoteException;
import com.lld.practice.StackOverflow.exception.QuestionNotFoundException;
import com.lld.practice.StackOverflow.model.Answer;
import com.lld.practice.StackOverflow.model.Question;
import com.lld.practice.StackOverflow.model.Tag;
import com.lld.practice.StackOverflow.model.User;
import com.lld.practice.StackOverflow.repository.AnswerRepository;
import com.lld.practice.StackOverflow.repository.QuestionRepository;
import com.lld.practice.StackOverflow.repository.UserRepository;
import com.lld.practice.StackOverflow.service.AnswerService;
import com.lld.practice.StackOverflow.service.QuestionService;
import com.lld.practice.StackOverflow.service.UserService;
import com.lld.practice.StackOverflow.strategy.SearchStrategy;

import java.util.List;
import java.util.Set;

public class StackOverflow {
    private final QuestionService questionService;
    private final AnswerService answerService;
    private final UserService userService;

    public StackOverflow(){
        QuestionRepository questionRepository = new QuestionRepository();
        AnswerRepository answerRepository = new AnswerRepository();
        UserRepository userRepository = new UserRepository();

        this.questionService = new QuestionService(questionRepository);
        this.answerService = new AnswerService(answerRepository, questionRepository);
        this.userService = new UserService(userRepository);
    }

    public User createUser(String id, String name, String email){
        return userService.createUser(id, name, email);
    }

    public Question postQuestion(String id, User author, String title, String content, Set<Tag> tags){
        return questionService.postQuestion(id, author, title, content, tags);
    }

    public Answer postAnswer(String id, String questionId, User author, String content) throws QuestionNotFoundException {
        return answerService.postAnswer(id, questionId, author, content);
    }

    public void voteQuestion(String questionId, User author, VoteType type) throws DuplicateVoteException {
        questionService.voteQuestion(questionId, author, type);
    }

    public void voteAnswer(String answerId, User author, VoteType type) throws DuplicateVoteException {
        answerService.voteAnswer(answerId, author, type);
    }

    public void commentQuestion(String questionId, User author, String content){
        questionService.commentQuestion(questionId, author, content);
    }

    public void commentAnswer(String answerId, User author, String content){
        answerService.commentAnswer(answerId, author, content);
    }

    public List<Question> searchQuestions(List<SearchStrategy> strategies) {
        List<Question> result = questionService.getALlQuestions();

        for(SearchStrategy strategy : strategies){
            result = strategy.filter(result);
        }

        return result;
    }

    public List<Question> getQuestionsByUser(String userId){
        return questionService.getQuestionsByUser(userId);
    }

    public List<Answer> getAnswersByUser(String userId){
        return answerService.getAnswersByUser(userId);
    }

    public void acceptAnswer(String questionId, String answerId){
        Question question = questionService.getQuestionById(questionId);
        Answer answer = answerService.getAnswerById(answerId);

        question.acceptAnswer(answer);
    }
}
