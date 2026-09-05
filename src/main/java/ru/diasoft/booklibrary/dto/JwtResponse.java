package ru.diasoft.booklibrary.dto;

import java.util.Set;

public record JwtResponse(String token, String type, String username, Set<String> roles) {
}
