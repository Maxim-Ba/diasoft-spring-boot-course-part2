package ru.diasoft.book_library.service;

import java.util.Optional;

import org.springframework.security.core.userdetails.UserDetailsService;

import ru.diasoft.book_library.model.User;

public interface UsersService extends UserDetailsService {

    Optional<User> findByUsername(String username);
}
