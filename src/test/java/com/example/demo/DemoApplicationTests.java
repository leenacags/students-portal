package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.context.TestPropertySource;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import tools.jackson.databind.ObjectMapper;


@SpringBootTest
@TestPropertySource(properties = {
		"app.security.jwt.secret=MDEyMzQ1Njc4OTAxMjM0NTY3ODkwMTIzNDU2Nzg5MDE="
})
@AutoConfigureMockMvc
@Transactional
class DemoApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private ObjectMapper objectMapper;

	@Test
	void contextLoads() {
	}

	@Test
	void registrationPersistsTheUserWithAnEncodedPassword() throws Exception {
		String email = UUID.randomUUID() + "@example.com";

		mockMvc.perform(post("/api/auth/register")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{"name":"Integration User","email":"%s","password":"integration-password"}
								""".formatted(email)))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.email").value(email))
				.andExpect(jsonPath("$.password").doesNotExist());

		User savedUser = userRepository.findByEmail(email).orElseThrow();
		assertTrue(passwordEncoder.matches("integration-password", savedUser.getPassword()));
	}

	@Test
	void registeredUserCanLogInWithTheOriginalPassword() throws Exception {
		String email = UUID.randomUUID() + "@example.com";

		mockMvc.perform(post("/api/auth/register")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{"name":"Login User","email":"%s","password":"login-password"}
								""".formatted(email)))
				.andExpect(status().isCreated());

		String loginResponse = mockMvc.perform(post("/api/auth/login")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{"email":"%s","password":"login-password"}
								""".formatted(email)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.name").value("Login User"))
				.andExpect(jsonPath("$.email").value(email))
				.andExpect(jsonPath("$.password").doesNotExist())
				.andReturn().getResponse().getContentAsString();

		String token = objectMapper.readTree(loginResponse).get("token").asText();
		mockMvc.perform(get("/api/protected-resource"))
				.andExpect(status().isUnauthorized());
		mockMvc.perform(get("/api/protected-resource")
						.header("Authorization", "bearer " + token))
				.andExpect(status().isNotFound());
		mockMvc.perform(get("/api/protected-resource")
						.header("Authorization", "Bearer invalid.token.value"))
				.andExpect(status().isUnauthorized());
	}
}
