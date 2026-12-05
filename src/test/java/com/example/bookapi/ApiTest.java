package com.example.bookapi;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest @AutoConfigureMockMvc
class ApiTest {
 @Autowired MockMvc mvc;
 @Test void documentation() throws Exception { mvc.perform(get("/v3/api-docs")).andExpect(status().isOk()).andExpect(jsonPath("$.paths['/api/books'].get").exists()).andExpect(jsonPath("$.paths['/api/books'].post").exists()).andExpect(jsonPath("$.paths['/api/books/{id}'].get").exists()).andExpect(jsonPath("$.paths['/api/books/{id}'].put").exists()).andExpect(jsonPath("$.paths['/api/books/{id}'].delete").exists()); }
 @Test void listBooks() throws Exception { mvc.perform(get("/api/books")).andExpect(status().isOk()); }
}
