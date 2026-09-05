package ru.diasoft.book_library.security;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;

class JwtServiceTest {

    private static final String SECRET = "BookLibraryJwtSecretKeyThatIsAtLeastThirtyTwoBytes";

    private JwtService jwtService;

    @BeforeEach
    void setUp() {
        jwtService = new JwtService(SECRET, 3_600_000);
    }

    @Test
    void generateToken_embedsUsernameAndRoles() {
        Authentication authentication = new UsernamePasswordAuthenticationToken(
                "admin",
                "n/a",
                List.of(new SimpleGrantedAuthority("ROLE_ADMIN")));

        String token = jwtService.generateToken(authentication);
        Authentication parsed = jwtService.parseAuthentication(token);

        assertThat(parsed.getName()).isEqualTo("admin");
        assertThat(parsed.getAuthorities())
                .extracting(Object::toString)
                .containsExactly("ROLE_ADMIN");
        assertThat(parsed.getCredentials()).isNull();
    }

    @Test
    void parseAuthentication_rejectsTokenSignedWithAnotherKey() {
        Authentication authentication = new UsernamePasswordAuthenticationToken(
                "user",
                "n/a",
                List.of(new SimpleGrantedAuthority("ROLE_USER")));
        String token = jwtService.generateToken(authentication);
        JwtService otherKey = new JwtService("AnotherSecretKeyThatIsAtLeastThirtyTwoBytes!!", 3_600_000);

        assertThatThrownBy(() -> otherKey.parseAuthentication(token))
                .isInstanceOf(JwtException.class);
    }

    @Test
    void parseAuthentication_rejectsExpiredToken() {
        JwtService shortLived = new JwtService(SECRET, 1);
        Authentication authentication = new UsernamePasswordAuthenticationToken(
                "user",
                "n/a",
                List.of(new SimpleGrantedAuthority("ROLE_USER")));
        String token = shortLived.generateToken(authentication);

        assertThatThrownBy(() -> {
            Thread.sleep(20);
            shortLived.parseAuthentication(token);
        }).isInstanceOf(ExpiredJwtException.class);
    }
}
