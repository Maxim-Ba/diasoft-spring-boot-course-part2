package ru.diasoft.book_library.controller;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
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
class BookControllerTest {

        @Autowired
        private MockMvc mockMvc;

        @Test
        void findAll_returnsSeededBooks() throws Exception {
                mockMvc.perform(get("/api/books"))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$", hasSize(2)))
                                .andExpect(jsonPath("$[0].title").value("Война и мир"))
                                .andExpect(jsonPath("$[0].author.name").value("Толстой"))
                                .andExpect(jsonPath("$[0].genre.name").value("Роман"))
                                .andExpect(jsonPath("$[1].title").value("Преступление и наказание"));
        }

        @Test
        void findById_returnsBook() throws Exception {
                mockMvc.perform(get("/api/books/1"))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.id").value(1))
                                .andExpect(jsonPath("$.title").value("Война и мир"))
                                .andExpect(jsonPath("$.author.id").value(1))
                                .andExpect(jsonPath("$.genre.id").value(1));
        }

        @Test
        void findById_returnsNotFound() throws Exception {
                mockMvc.perform(get("/api/books/999"))
                                .andExpect(status().isNotFound());
        }

        @Test
        @WithMockUser(username = "admin", roles = "ADMIN")
        void create_returnsCreatedBook() throws Exception {
                mockMvc.perform(post("/api/books")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                                {
                                                  "title": "Идиот",
                                                  "authorId": 2,
                                                  "genreId": 1
                                                }
                                                """))
                                .andExpect(status().isCreated())
                                .andExpect(header().string("Location", containsString("/api/books/")))
                                .andExpect(jsonPath("$.id").isNumber())
                                .andExpect(jsonPath("$.title").value("Идиот"))
                                .andExpect(jsonPath("$.author.name").value("Достоевский"))
                                .andExpect(jsonPath("$.genre.name").value("Роман"));
        }

        @Test
        @WithMockUser(username = "admin", roles = "ADMIN")
        void create_returnsNotFoundWhenAuthorMissing() throws Exception {
                mockMvc.perform(post("/api/books")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                                {
                                                  "title": "Идиот",
                                                  "authorId": 999,
                                                  "genreId": 1
                                                }
                                                """))
                                .andExpect(status().isNotFound())
                                .andExpect(jsonPath("$.status").value(404))
                                .andExpect(jsonPath("$.message").value(containsString("Автор не найден")));
        }

        @Test
        @WithMockUser(username = "admin", roles = "ADMIN")
        void create_returnsNotFoundWhenGenreMissing() throws Exception {
                mockMvc.perform(post("/api/books")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                                {
                                                  "title": "Идиот",
                                                  "authorId": 1,
                                                  "genreId": 999
                                                }
                                                """))
                                .andExpect(status().isNotFound())
                                .andExpect(jsonPath("$.status").value(404))
                                .andExpect(jsonPath("$.message").value(containsString("Жанр не найден")));
        }

        @Test
        @WithMockUser(username = "admin", roles = "ADMIN")
        void create_returnsBadRequestWhenTitleBlank() throws Exception {
                mockMvc.perform(post("/api/books")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                                {
                                                  "title": "",
                                                  "authorId": 1,
                                                  "genreId": 1
                                                }
                                                """))
                                .andExpect(status().isBadRequest())
                                .andExpect(jsonPath("$.message").value(containsString("title")));
        }

        @Test
        @WithMockUser(username = "admin", roles = "ADMIN")
        void update_changesBook() throws Exception {
                mockMvc.perform(put("/api/books/1")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                                {
                                                  "title": "Анна Каренина",
                                                  "authorId": 1,
                                                  "genreId": 2
                                                }
                                                """))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.id").value(1))
                                .andExpect(jsonPath("$.title").value("Анна Каренина"))
                                .andExpect(jsonPath("$.genre.name").value("Классика"));
        }

        @Test
        @WithMockUser(username = "admin", roles = "ADMIN")
        void update_returnsNotFound() throws Exception {
                mockMvc.perform(put("/api/books/999")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                                {
                                                  "title": "Анна Каренина",
                                                  "authorId": 1,
                                                  "genreId": 1
                                                }
                                                """))
                                .andExpect(status().isNotFound());
        }

        @Test
        @WithMockUser(username = "admin", roles = "ADMIN")
        void delete_returnsNoContent() throws Exception {
                mockMvc.perform(delete("/api/books/1"))
                                .andExpect(status().isNoContent());

                mockMvc.perform(get("/api/books/1"))
                                .andExpect(status().isNotFound());
        }

        @Test
        @WithMockUser(username = "admin", roles = "ADMIN")
        void delete_returnsNotFound() throws Exception {
                mockMvc.perform(delete("/api/books/999"))
                                .andExpect(status().isNotFound());
        }

        @Test
        void findComments_returnsSeededComment() throws Exception {
                mockMvc.perform(get("/api/books/1/comments"))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$", hasSize(1)))
                                .andExpect(jsonPath("$[0].text").value("Классика русской литературы"))
                                .andExpect(jsonPath("$[0].bookId").value(1));
        }

        @Test
        void findComments_returnsNotFoundForMissingBook() throws Exception {
                mockMvc.perform(get("/api/books/999/comments"))
                                .andExpect(status().isNotFound());
        }

        @Test
        @WithMockUser(username = "admin", roles = "ADMIN")
        void addComment_returnsCreatedComment() throws Exception {
                mockMvc.perform(post("/api/books/1/comments")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                                {
                                                  "text": "Новый комментарий"
                                                }
                                                """))
                                .andExpect(status().isCreated())
                                .andExpect(header().string("Location", containsString("/api/comments/")))
                                .andExpect(jsonPath("$.text").value("Новый комментарий"))
                                .andExpect(jsonPath("$.bookId").value(1));
        }

        @Test
        void create_forbiddenForUser() throws Exception {
                mockMvc.perform(post("/api/books")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                                {
                                                  "title": "Идиот",
                                                  "authorId": 2,
                                                  "genreId": 1
                                                }
                                                """))
                                .andExpect(status().isForbidden())
                                .andExpect(jsonPath("$.message").value("Недостаточно прав"));
        }

        @ParameterizedTest
        @CsvSource({
                        "GET, /api/books",
                        "GET, /api/books/1",
                        "POST, /api/books",
                        "PUT, /api/books/1",
                        "DELETE, /api/books/1",
                        "GET, /api/books/1/comments",
                        "POST, /api/books/1/comments"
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
