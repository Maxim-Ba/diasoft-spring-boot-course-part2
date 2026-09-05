package ru.diasoft.booklibrary.service;

import ru.diasoft.booklibrary.dto.JwtResponse;

public interface AuthService {

    JwtResponse login(String username, String password);
}
