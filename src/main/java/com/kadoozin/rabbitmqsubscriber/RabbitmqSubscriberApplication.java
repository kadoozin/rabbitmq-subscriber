package com.kadoozin.rabbitmqsubscriber;

import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableRabbit
public class RabbitmqSubscriberApplication {

    public static void main(String[] args) {
        SpringApplication.run(RabbitmqSubscriberApplication.class, args);
    }

}
