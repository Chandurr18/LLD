package com.lld.practice.StackOverflow.repository;

import com.lld.practice.StackOverflow.enums.VoteType;
import com.lld.practice.StackOverflow.exception.DuplicateVoteException;
import com.lld.practice.StackOverflow.model.*;
import com.lld.practice.StackOverflow.observer.ReputationManager;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class AnswerRepository {
    private final Map<String, Answer> answers;
    private final Map<String, List<Answer>> usersToAnswers;
    private final Map<String, List<Answer>> questionsToAnswers;

    public AnswerRepository(){
        this.answers = new ConcurrentHashMap<>();
        this.usersToAnswers = new ConcurrentHashMap<>();
        this.questionsToAnswers = new ConcurrentHashMap<>();
    }

    public Answer createAnswer(String id, String questionid, User author, String content){
        Answer answer = new Answer(id, questionid, author, content);

        answer.addObserver(new ReputationManager());

        answers.put(id, answer);
        usersToAnswers.computeIfAbsent(author.getId(), k -> new CopyOnWriteArrayList<>()).add(answer);
        questionsToAnswers.computeIfAbsent(questionid, k -> new CopyOnWriteArrayList<>()).add(answer);

        return answer;
    }

    public List<Answer> getAnswersByUser(String userid){
        return usersToAnswers.get(userid);
    }

    public List<Answer> getAnswersByQuestion(String questionId){
        return questionsToAnswers.get(questionId);
    }

    public void voteAnswer(String answerId, User user, VoteType voteType) throws DuplicateVoteException {
        Answer answer = answers.get(answerId);
        Vote vote = new Vote(user, voteType);

        answer.addVote(vote);
    }

    public void commentAnswer(String answerId, User user, String content){
        Answer answer = answers.get(answerId);
        Comment comment = new Comment(user, content);

        answer.addComment(comment);
    }

    public Answer getAnswerById(String answerId){
        return answers.get(answerId);
    }

}
