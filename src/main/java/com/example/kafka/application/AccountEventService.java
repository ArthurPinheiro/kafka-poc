package com.example.kafka.application;

import com.example.kafka.domain.AccountCreatedEvent;
import com.example.kafka.ports.in.CreateAccountUseCase;
import com.example.kafka.ports.out.PublishAccountEventPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AccountEventService implements CreateAccountUseCase {

    private final PublishAccountEventPort publishAccountEventPort;

    @Override
    public void createAccount(String owner) {
        AccountCreatedEvent event = new AccountCreatedEvent(
                UUID.randomUUID().toString(), owner, Instant.now()
        );
        publishAccountEventPort.publish(event);
    }
}
