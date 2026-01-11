package com.example.webflux.todo.services;

import java.time.Instant;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.webflux.todo.model.dao.UserModel;
import com.example.webflux.todo.model.dto.CookiePayload;
import com.example.webflux.todo.model.dto.JWTPayload;
import com.example.webflux.todo.model.request.CreateUserRequest;
import com.example.webflux.todo.model.request.LoginRequest;
import com.example.webflux.todo.model.response.CreateUserResponse;
import com.example.webflux.todo.model.response.UserResponse;
import com.example.webflux.todo.repositories.UserRepository;
import com.mongodb.DuplicateKeyException;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
@Service
public class UserService {
    private final UserRepository userRepository;
    private final JWTService jwtService;

    public Mono<ResponseEntity<CreateUserResponse>> createUser(CreateUserRequest body){
        UserModel model = UserModel.builder()
                                            .username(body.getUsername())
                                            .password(HashService.encode(body.getPassword())) // To encrypt password
                                            .name(body.getUsername())
                                            .createdDatetime(Instant.now().toEpochMilli())
                                            .build();
        return userRepository.save(model)
        .onErrorResume(throwable->{
            if(throwable instanceof DuplicateKeyException){
                return Mono.error(new ResponseStatusException(HttpStatus.CONFLICT,"CONFLICT"));
            }
            return Mono.error(new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,"SERVICE_UNAVAILABLE"));
        })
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

    public Mono<ResponseEntity<JWTPayload>> login(LoginRequest body){
        return userRepository.findByUsername(body.getUsername())
                .flatMap(model->{
                    boolean isMatchPassword = HashService.compare(body.getPassword(), model.getPassword());
                    if(!isMatchPassword){
                        return Mono.error(new ResponseStatusException(HttpStatus.UNAUTHORIZED,"UNAUTHORIZED"));
                    }
                    JWTPayload payload = JWTPayload.builder().id(model.getId()).build();
                    String token = jwtService.generate(payload);
                    ResponseCookie cookie = ResponseCookie.from("token",token).build();

                    return Mono.just(ResponseEntity.ok()
                    .header(HttpHeaders.SET_COOKIE, cookie.toString())
                    .body(payload)
                );
                });
    }

    public Mono<ResponseEntity<UserResponse>> getMyData(CookiePayload cookie){
        JWTPayload payload = jwtService.decode(cookie.getToken(), JWTPayload.class);
        String id = payload.getId();

        return userRepository.findById(id)
        .flatMap(model->Mono.just(
            ResponseEntity.ok().body(mapUserModelToUserResponse(model))
            )
        );
    } 

    private UserResponse mapUserModelToUserResponse(UserModel model){
        return UserResponse.builder()
                    .id(model.getId())
                    .username(model.getUsername())
                    .name(model.getName())
                    .createdDatetime(model.getCreatedDatetime())
                    .build();
    }
}
