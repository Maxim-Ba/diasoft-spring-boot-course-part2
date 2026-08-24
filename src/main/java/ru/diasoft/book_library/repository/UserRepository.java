package ru.diasoft.book_library.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import ru.diasoft.book_library.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);
}
