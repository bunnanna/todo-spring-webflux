package com.example.webflux.todo.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.webflux.todo.model.request.CreateUserRequest;
import com.example.webflux.todo.model.response.CreateUserResponse;
import com.example.webflux.todo.services.UserService;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/sign-up")
    private final Mono<ResponseEntity<CreateUserResponse>> signUp(@RequestBody CreateUserRequest body){
        return userService.createUser(body);
    }
}
