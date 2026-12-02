package com.lld.practice.StackOverflow.exception;

public class DuplicateVoteException extends Throwable{
    public DuplicateVoteException(String description) { super(description); }
}
