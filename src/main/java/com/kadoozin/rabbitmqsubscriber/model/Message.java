package com.kadoozin.rabbitmqsubscriber.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Mensagem recebida do RabbitMQ")
public class Message implements Serializable {

    @Schema(description = "Identificador único da mensagem", example = "123e4567-e89b-12d3-a456-426614174000")
    private String id;

    @Schema(description = "Conteúdo da mensagem", example = "Eae, RabbitMQ!")
    private String content;

    @Schema(description = "Timestamp de envio da mensagem", example = "2026-06-03T10:30:00")
    private LocalDateTime timestamp;
}
