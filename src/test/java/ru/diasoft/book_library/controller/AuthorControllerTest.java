package ru.diasoft.book_library.controller;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.request;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithAnonymousUser;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
@WithMockUser(username = "user")
@TestPropertySource(properties = {
        "spring.main.web-application-type=servlet",
        "spring.shell.interactive.enabled=false"
})
class AuthorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void findAll_returnsSeededAuthors() throws Exception {
        mockMvc.perform(get("/api/authors"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].name").value("Толстой"))
                .andExpect(jsonPath("$[1].name").value("Достоевский"));
    }

    @Test
    void findById_returnsAuthor() throws Exception {
        mockMvc.perform(get("/api/authors/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Толстой"));
    }

    @Test
    void findById_returnsNotFound() throws Exception {
        mockMvc.perform(get("/api/authors/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser(username = "admin", roles = "ADMIN")
    void create_returnsCreatedAuthor() throws Exception {
        mockMvc.perform(post("/api/authors")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "name": "Чехов"
                        }
                        """))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", containsString("/api/authors/")))
                .andExpect(jsonPath("$.name").value("Чехов"));
    }

    @Test
    void create_forbiddenForUser() throws Exception {
        mockMvc.perform(post("/api/authors")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "name": "Чехов"
                        }
                        """))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.message").value("Недостаточно прав"));
    }

    @ParameterizedTest
    @CsvSource({
            "GET, /api/authors",
            "GET, /api/authors/1",
            "POST, /api/authors"
    })
    @WithAnonymousUser
    void endpointsAreProtectedFromAnonymousUsers(String method, String url) throws Exception {
        mockMvc.perform(request(HttpMethod.valueOf(method), url)
                .contentType(MediaType.APPLICATION_JSON)
                .content("{}"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.message").value("Требуется аутентификация"));
    }
}
