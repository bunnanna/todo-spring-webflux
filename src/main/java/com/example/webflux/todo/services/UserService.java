package com.example.webflux.todo.services;

import java.time.Instant;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.webflux.todo.model.dao.UserModel;
import com.example.webflux.todo.model.request.CreateUserRequest;
import com.example.webflux.todo.model.response.CreateUserResponse;
import com.example.webflux.todo.repositories.UserRepository;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
@Service
public class UserService {
    private final UserRepository userRepository;

    public Mono<ResponseEntity<CreateUserResponse>> createUser(CreateUserRequest body){
        UserModel model = UserModel.builder()
                                            .username(body.getUsername())
                                            .password(body.getPassword()) // To encrypt password
                                            .name(body.getUsername())
                                            .createdDatetime(Instant.now().toEpochMilli())
                                            .build();
        return userRepository.save(model)
        .flatMap(savedModel-> Mono.just(
                ResponseEntity.ok(mapUserModelToCreateUserResponse(savedModel))
            )
        );
    }

    private CreateUserResponse mapUserModelToCreateUserResponse(UserModel model){
        return CreateUserResponse.builder()
                    .username(model.getUsername())
                    .name(model.getName())
                    .createdDatetime(model.getCreatedDatetime())
                    .build();
    }
}
