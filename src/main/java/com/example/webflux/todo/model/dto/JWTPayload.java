package com.example.webflux.todo.model.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class JWTPayload {
    private String id;
}
