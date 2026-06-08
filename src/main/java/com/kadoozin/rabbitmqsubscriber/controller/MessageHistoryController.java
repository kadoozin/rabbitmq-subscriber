package com.kadoozin.rabbitmqsubscriber.controller;

import com.kadoozin.rabbitmqsubscriber.model.Message;
import com.kadoozin.rabbitmqsubscriber.service.MessageHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/messages")
@RequiredArgsConstructor
public class MessageHistoryController implements MessageHistoryApi {

    private final MessageHistoryService historyService;

    @Override
    public List<Message> getMessages() {
        return historyService.getAll();
    }
}
