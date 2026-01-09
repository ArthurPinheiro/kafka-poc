package com.example.kafka.domain;

import java.time.Instant;

public record AccountCreatedEvent(
        String id, String owner, Instant createdAt
) {
}
