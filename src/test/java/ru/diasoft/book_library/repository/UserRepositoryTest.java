package ru.diasoft.book_library.repository;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import ru.diasoft.book_library.model.User;

@SpringBootTest
@Transactional
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void findByUsername_returnsSeededUserWithRole() {
        User user = userRepository.findByUsername("user").orElseThrow();

        assertThat(user.getUsername()).isEqualTo("user");
        assertThat(user.getPassword()).isNotBlank();
        assertThat(user.getRoles()).containsExactly("ROLE_USER");
    }

    @Test
    void findByUsername_returnsSeededAdmin() {
        User admin = userRepository.findByUsername("admin").orElseThrow();

        assertThat(admin.getRoles()).containsExactly("ROLE_ADMIN");
    }
}
