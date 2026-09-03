package ru.diasoft.book_library.service;

import ru.diasoft.book_library.dto.JwtResponse;

public interface AuthService {

    JwtResponse login(String username, String password);
}
