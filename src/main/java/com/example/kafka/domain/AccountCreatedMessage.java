package com.example.kafka.domain;

public record AccountCreatedMessage(String id, String name, int accountNumber) {
}
