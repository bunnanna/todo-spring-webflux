package com.example.webflux.todo.model.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CreateUserResponse {
    private String username;
    private String name;
    private Long createdDatetime;
}

