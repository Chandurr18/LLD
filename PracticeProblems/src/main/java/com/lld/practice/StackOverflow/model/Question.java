package com.lld.practice.StackOverflow.model;

import com.lld.practice.StackOverflow.enums.EventType;
import com.lld.practice.StackOverflow.enums.VoteType;
import com.lld.practice.StackOverflow.exception.DuplicateVoteException;
import com.lld.practice.StackOverflow.observer.EventObserver;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

@Getter
public class Question implements Votable, Commentable{
    private final String id;
    private final String title;
    private final String content;
    private final User author;
    private LocalDateTime createdAt;
    private final AtomicInteger voteCount;

    private Answer acceptedAnswer;

    private final List<Comment> comments;
    private final Map<String, Vote> voters;
    private final List<Answer> answers;
    private final Set<Tag> tags;

    private final List<EventObserver> observers;

    public Question(String id, User author, String title, String content, Set<Tag> tags){
        this.id = id;
        this.author = author;
        this.title = title;
        this.content = content;
        this.createdAt = LocalDateTime.now();
        this.voteCount = new AtomicInteger(0);

        this.comments = new CopyOnWriteArrayList<>();
        this.voters = new ConcurrentHashMap<>();
        this.answers = new CopyOnWriteArrayList<>();
        this.tags = tags;

        this.observers = new CopyOnWriteArrayList<>();
    }

    public void addObserver(EventObserver observer){
        this.observers.add(observer);
    }

    protected void notifyObservers(Event event) {
        observers.forEach(o -> o.onQuestionEventPublished(event, this));
    }

    @Override
    public void addComment(Comment comment) {
        comments.add(comment);
    }

    @Override
    public synchronized void addVote(Vote vote) throws DuplicateVoteException {
        String userId = vote.getVoter().getId();

        Vote existingVote = voters.get(userId);

        // Case 1: User is voting with the same vote again
        if (existingVote != null && existingVote.getType() == vote.getType()) {
            throw  new DuplicateVoteException("User has already voted");
        }

        int scoreChange;

        // Case 2: User is changing their vote
        if(voters.containsKey(userId)) {
            scoreChange = (vote.getType() == VoteType.UPVOTE) ? 2 : -2;
        }
        // Case 3: First-time vote
        else {
            scoreChange = (vote.getType() == VoteType.UPVOTE) ? 1 : -1;
        }

        // Store/update the user's vote
        voters.put(userId, vote);

        // Update the question score
        voteCount.addAndGet(scoreChange);

        // Publish event
        EventType eventType = (vote.getType() == VoteType.UPVOTE ? EventType.UPVOTE_QUESTION : EventType.DOWNVOTE_QUESTION);

        notifyObservers(new Event(eventType, vote.getVoter()));
    }

    public synchronized void acceptAnswer(Answer answer){
        if(answer == null) return;
        if(!id.equals(answer.getQuestionId())) return;
        if (author.getId().equals(answer.getAuthor().getId())) return;

        if (acceptedAnswer != null) return;

        System.out.println(answer.getAuthor().getName() + " answer accepted!!!");
        this.acceptedAnswer = answer;
        answer.markAsAccepted(author);
    }
}
