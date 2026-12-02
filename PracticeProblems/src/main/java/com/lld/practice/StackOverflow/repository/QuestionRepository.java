package com.lld.practice.StackOverflow.repository;

import com.lld.practice.StackOverflow.enums.VoteType;
import com.lld.practice.StackOverflow.exception.DuplicateVoteException;
import com.lld.practice.StackOverflow.model.*;
import com.lld.practice.StackOverflow.observer.ReputationManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class QuestionRepository {
    private final Map<String, Question> questions;
    private final Map<String, List<Question>> usersToQuestions;

    public QuestionRepository(){
        this.questions = new ConcurrentHashMap<>();
        this.usersToQuestions = new ConcurrentHashMap<>();
    }

    public Question createQuestion(String id, User author, String title, String content, Set<Tag> tags){
        Question question = new Question(id, author, title, content, tags);

        question.addObserver(new ReputationManager());

        questions.put(id, question);
        usersToQuestions.computeIfAbsent(author.getId(), k -> new ArrayList<>()).add(question);

        return question;
    }

    public List<Question> getQuestionsByUser(String userid){
        return usersToQuestions.get(userid);
    }

    public void voteQuestion(String questionId, User user, VoteType voteType) throws DuplicateVoteException {
        Question question = questions.get(questionId);
        Vote vote = new Vote(user, voteType);

        question.addVote(vote);
    }

    public void commentQuestion(String questionId, User user, String content){
        Question question = questions.get(questionId);
        Comment comment = new Comment(user, content);

        question.addComment(comment);
    }

    public Question getQuestionById(String questionId) {
        return questions.get(questionId);
    }

    public List<Question> getAllQuestions() {
        return new ArrayList<>(questions.values());
    }
}
