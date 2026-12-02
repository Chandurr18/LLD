package com.lld.practice.StackOverflow.model;

import com.lld.practice.StackOverflow.exception.DuplicateVoteException;

public interface Votable {
    void addVote(Vote vote) throws DuplicateVoteException;
}
