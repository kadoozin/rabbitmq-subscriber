package com.kadoozin.rabbitmqsubscriber.controller;

import com.kadoozin.rabbitmqsubscriber.model.Message;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Tag(name = "Messages", description = "Histórico de mensagens recebidas via RabbitMQ")
public interface MessageHistoryApi {

    @Operation(summary = "Listar mensagens", description = "Retorna todas as mensagens recebidas do RabbitMQ")
    @ApiResponse(responseCode = "200", description = "Lista de mensagens",
            content = @Content(mediaType = "application/json",
                    array = @ArraySchema(schema = @Schema(implementation = Message.class))))
    @GetMapping
    List<Message> getMessages();
}
