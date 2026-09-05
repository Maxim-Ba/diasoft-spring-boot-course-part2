package ru.diasoft.booklibrary.service;

import java.util.Optional;

import org.springframework.security.core.userdetails.UserDetailsService;

import ru.diasoft.booklibrary.model.User;

public interface UsersService extends UserDetailsService {

    Optional<User> findByUsername(String username);
}
