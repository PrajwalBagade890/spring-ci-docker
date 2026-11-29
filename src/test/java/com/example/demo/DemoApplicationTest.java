package com.example.demo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest
@AutoConfigureMockMvc
class DemoApplicationTest {
 @Autowired MockMvc mvc;
 @Test void helloReturnsExpectedMessage() throws Exception {
  mvc.perform(get("/hello")).andExpect(status().isOk()).andExpect(content().string("Hello from Spring Boot CI/CD!"));
 }
 @Test void unknownEndpointReturnsNotFound() throws Exception { mvc.perform(get("/missing")).andExpect(status().isNotFound()); }
}
