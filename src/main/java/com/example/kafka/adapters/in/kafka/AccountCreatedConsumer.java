package com.example.kafka.adapters.in.kafka;

import com.example.kafka.domain.AccountCreatedEvent;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class AccountCreatedConsumer {

    private final ObjectMapper objectMapper;

    @KafkaListener(topics = "${spring.kafka.topics.account-created}", groupId = "poc-kafka")
    public void process(ConsumerRecord<String, AccountCreatedEvent> record) throws JsonProcessingException {
        var message = record.value();
        log.info("Message received: {}", objectMapper.writeValueAsString(message));
    }
}
