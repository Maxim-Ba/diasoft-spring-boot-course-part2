package ru.diasoft.book_library.dto;

import java.util.Set;

public record JwtResponse(String token, String type, String username, Set<String> roles) {
}
