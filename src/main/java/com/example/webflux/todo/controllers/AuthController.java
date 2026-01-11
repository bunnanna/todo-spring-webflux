package com.example.webflux.todo.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.webflux.todo.model.dto.JWTPayload;
import com.example.webflux.todo.model.request.LoginRequest;
import com.example.webflux.todo.services.UserService;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;

    @PostMapping("/login")
    public Mono<ResponseEntity<JWTPayload>> login(@RequestBody LoginRequest body) {
        return userService.login(body);
    }
    
}
