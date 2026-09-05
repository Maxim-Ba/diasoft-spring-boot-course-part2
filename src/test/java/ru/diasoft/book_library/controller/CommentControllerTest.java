package ru.diasoft.book_library.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.request;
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
class CommentControllerTest {

        @Autowired
        private MockMvc mockMvc;

        @Test
        void findById_returnsComment() throws Exception {
                mockMvc.perform(get("/api/comments/1"))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.id").value(1))
                                .andExpect(jsonPath("$.text").value("Классика русской литературы"))
                                .andExpect(jsonPath("$.bookId").value(1));
        }

        @Test
        void findById_returnsNotFound() throws Exception {
                mockMvc.perform(get("/api/comments/999"))
                                .andExpect(status().isNotFound());
        }

        @Test
        @WithMockUser(username = "admin", roles = "ADMIN")
        void update_changesText() throws Exception {
                mockMvc.perform(put("/api/comments/1")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                                {
                                                  "text": "Обновлённый комментарий"
                                                }
                                                """))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.id").value(1))
                                .andExpect(jsonPath("$.text").value("Обновлённый комментарий"));
        }

        @Test
        @WithMockUser(username = "admin", roles = "ADMIN")
        void update_returnsNotFound() throws Exception {
                mockMvc.perform(put("/api/comments/999")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                                {
                                                  "text": "Нет такого"
                                                }
                                                """))
                                .andExpect(status().isNotFound());
        }

        @Test
        @WithMockUser(username = "admin", roles = "ADMIN")
        void delete_returnsNoContent() throws Exception {
                mockMvc.perform(delete("/api/comments/1"))
                                .andExpect(status().isNoContent());

                mockMvc.perform(get("/api/comments/1"))
                                .andExpect(status().isNotFound());
        }

        @Test
        @WithMockUser(username = "admin", roles = "ADMIN")
        void delete_returnsNotFound() throws Exception {
                mockMvc.perform(delete("/api/comments/999"))
                                .andExpect(status().isNotFound());
        }

        @Test
        void update_forbiddenForUser() throws Exception {
                mockMvc.perform(put("/api/comments/1")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                                {
                                                  "text": "Обновлённый комментарий"
                                                }
                                                """))
                                .andExpect(status().isForbidden())
                                .andExpect(jsonPath("$.message").value("Недостаточно прав"));
        }

        @ParameterizedTest
        @CsvSource({
                        "GET, /api/comments/1",
                        "PUT, /api/comments/1",
                        "DELETE, /api/comments/1"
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
