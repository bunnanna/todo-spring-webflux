package com.example.webflux.todo.services;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class HashService {
    
    static String encode(String text){
        PasswordEncoder encoder = new BCryptPasswordEncoder();
        return encoder.encode(text);
    }

    static boolean compare(String text, String hashedText){
        PasswordEncoder encoder = new BCryptPasswordEncoder();
        return encoder.matches(text, hashedText);
    }
}
