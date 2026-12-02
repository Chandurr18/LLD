package com.lld.practice.StackOverflow.model;

import com.lld.practice.StackOverflow.enums.EventType;
import com.lld.practice.StackOverflow.enums.VoteType;
import com.lld.practice.StackOverflow.exception.DuplicateVoteException;
import com.lld.practice.StackOverflow.observer.EventObserver;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

@Getter
public class Answer implements Commentable, Votable{
    private final String id;
    private final String content;
    private final User author;
    private final String questionId;
    private LocalDateTime createdAt;

    private boolean isAccepted;
    private final AtomicInteger voteCount;

    private final List<Comment> comments;
    private final Map<String, Vote> voters;

    private final List<EventObserver> observers;

    public Answer(String id, String questionId, User author, String content){
        this.id = id;
        this.author = author;
        this.questionId = questionId;
        this.content = content;
        this.createdAt = LocalDateTime.now();
        this.isAccepted = false;
        this.voteCount = new AtomicInteger(0);

        this.comments = new CopyOnWriteArrayList<>();
        this.voters = new ConcurrentHashMap<>();

        this.observers = new CopyOnWriteArrayList<>();
    }

    public void addObserver(EventObserver observer){
        this.observers.add(observer);
    }

    protected void notifyObservers(Event event) {
        observers.forEach(o -> o.onAnswerEventPublished(event, this));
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
        if (existingVote != null) {
            scoreChange = (vote.getType() == VoteType.UPVOTE) ? 2 : -2;
        }
        // Case 3: First-time vote
        else {
            scoreChange = (vote.getType() == VoteType.UPVOTE) ? 1 : -1;
        }

        // Store/update the user's vote
        voters.put(userId, vote);

        // Update the answer score
        voteCount.addAndGet(scoreChange);

        // Publish event
        EventType eventType = (vote.getType() == VoteType.UPVOTE)
                ? EventType.UPVOTE_ANSWER
                : EventType.DOWNVOTE_ANSWER;

        notifyObservers(new Event(eventType, vote.getVoter()));
    }

    public void markAsAccepted(User user){
        notifyObservers(new Event(EventType.ACCEPT_ANSWER, user));
        this.isAccepted = true;
    }
}

