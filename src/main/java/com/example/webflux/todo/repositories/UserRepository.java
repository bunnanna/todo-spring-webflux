package com.example.webflux.todo.repositories;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

import com.example.webflux.todo.model.dao.UserModel;

import reactor.core.publisher.Mono;


public interface UserRepository extends ReactiveMongoRepository<UserModel,String> {
    Mono<UserModel> findByUsername(String username);
}
