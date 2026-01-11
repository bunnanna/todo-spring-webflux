package com.example.webflux.todo.services;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpCookie;
import org.springframework.stereotype.Component;
import org.springframework.util.MultiValueMap;
import org.springframework.web.server.ServerWebExchange;

import lombok.RequiredArgsConstructor;
import tools.jackson.databind.ObjectMapper;

@Component
@RequiredArgsConstructor
public class CookieService {

    private final ObjectMapper objectMapper;

    public <T> T resolve(ServerWebExchange exchange, Class<T> clazz) {

        MultiValueMap<String, HttpCookie> cookies =
                exchange.getRequest().getCookies();
        // Flatten to Map<String, String>
        Map<String, String> cookieMap = new HashMap<>();

        cookies.forEach((key, values) -> {
            if (!values.isEmpty()) {
                cookieMap.put(key, values.get(0).getValue());
            }
        });

        try {
            return objectMapper.convertValue(cookieMap, clazz);
        } catch (Exception e) {
            return objectMapper.convertValue(Collections.emptyMap(), clazz);
        }
    }
}

