package com.example.kafka.adapters.out.kafka;

import com.example.kafka.domain.AccountCreatedEvent;
import com.example.kafka.ports.out.PublishAccountEventPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class AccountCreatedEventProducer implements PublishAccountEventPort {

    @Value("${spring.kafka.topics.account-created}")
    private String topic;

    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Override
    public void publish(AccountCreatedEvent event) {

        kafkaTemplate.send(topic, event.id(), event)
                .whenComplete((success, ex) -> {
                    if (ex != null) {
                        log.error("Failed to send accountCreatedEvent", ex);
                    } else {
                        log.info("Successfully send accountCreatedEvent, topic={}, offset={}", topic, success.getRecordMetadata().offset());
                    }
                });
    }
}
