package com.example.demo.dto;

public record LoginResponse(String token, Long id, String name, String email) {
}
