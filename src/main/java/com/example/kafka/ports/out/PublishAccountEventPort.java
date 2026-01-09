package com.example.kafka.ports.out;

import com.example.kafka.domain.AccountCreatedEvent;

public interface PublishAccountEventPort {

    void publish(AccountCreatedEvent event);
}
