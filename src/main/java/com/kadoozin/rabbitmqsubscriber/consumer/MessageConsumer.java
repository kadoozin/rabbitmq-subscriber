package com.kadoozin.rabbitmqsubscriber.consumer;

import com.kadoozin.rabbitmqsubscriber.model.Message;
import com.kadoozin.rabbitmqsubscriber.service.MessageHistoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class MessageConsumer {

    private final MessageHistoryService historyService;

    @RabbitListener(queues = "publisher-queue")
    public void consume(Message message) {
        log.info("Mensagem recebida -> id: {}, content: {}, timestamp: {}",
                message.getId(), message.getContent(), message.getTimestamp());
        historyService.add(message);
    }
}
