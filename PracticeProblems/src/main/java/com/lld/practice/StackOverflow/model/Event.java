package com.lld.practice.StackOverflow.model;

import com.lld.practice.StackOverflow.enums.EventType;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class Event {
    private final EventType eventType;
    private final User actor;
}
