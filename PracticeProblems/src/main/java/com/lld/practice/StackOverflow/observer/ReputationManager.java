package com.lld.practice.StackOverflow.observer;

import com.lld.practice.StackOverflow.model.Answer;
import com.lld.practice.StackOverflow.model.Event;
import com.lld.practice.StackOverflow.model.Question;
import com.lld.practice.StackOverflow.model.User;

public class ReputationManager implements EventObserver{
    private static final int QUESTION_UPVOTE_REP = 5;
    private static final int ANSWER_UPVOTE_REP = 10;
    private static final int ACCEPTED_ANSWER_REP = 15;
    private static final int DOWNVOTE_REP_PENALTY = -1; // Penalty for the voter
    private static final int POST_DOWNVOTED_REP_PENALTY = -2; // Penalty for the post author

    @Override
    public void onAnswerEventPublished(Event event, Answer answer) {
        User answerAuthor = answer.getAuthor();
        switch (event.getEventType()) {
            case UPVOTE_ANSWER:
                answerAuthor.updateReputation(ANSWER_UPVOTE_REP);
                break;
            case DOWNVOTE_ANSWER:
                answerAuthor.updateReputation(POST_DOWNVOTED_REP_PENALTY);
                event.getActor().updateReputation(DOWNVOTE_REP_PENALTY);
                break;
            case ACCEPT_ANSWER:
                answerAuthor.updateReputation(ACCEPTED_ANSWER_REP);
                break;
        }
    }

    @Override
    public void onQuestionEventPublished(Event event, Question question) {
        User questionAuthor = question.getAuthor();
        switch (event.getEventType()) {
            case UPVOTE_QUESTION:
                questionAuthor.updateReputation(QUESTION_UPVOTE_REP);
                break;
            case DOWNVOTE_QUESTION:
                questionAuthor.updateReputation(POST_DOWNVOTED_REP_PENALTY);
                event.getActor().updateReputation(DOWNVOTE_REP_PENALTY); // voter penalty
                break;
        }
    }
}
