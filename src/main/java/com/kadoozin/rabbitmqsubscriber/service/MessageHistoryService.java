package com.kadoozin.rabbitmqsubscriber.service;

import com.kadoozin.rabbitmqsubscriber.model.Message;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class MessageHistoryService {

    private final List<Message> messages = Collections.synchronizedList(new ArrayList<>());

    public void add(Message message) {
        messages.add(message);
    }

    public List<Message> getAll() {
        return List.copyOf(messages);
    }
}
