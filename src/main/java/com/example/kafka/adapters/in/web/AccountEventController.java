package com.example.kafka.adapters.in.web;

import com.example.kafka.adapters.in.dto.CreateAccountRequest;
import com.example.kafka.ports.in.CreateAccountUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountEventController {

    private final CreateAccountUseCase useCase;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createAccount(@RequestBody CreateAccountRequest request) {
        useCase.createAccount(request.owner());
    }
}
