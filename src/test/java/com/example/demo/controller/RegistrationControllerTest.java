package com.example.demo.controller;

import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.options;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.example.demo.config.CorsConfig;
import com.example.demo.config.JwtConfig;
import com.example.demo.config.SecurityConfig;
import com.example.demo.entity.User;
import com.example.demo.exception.ApiExceptionHandler;
import com.example.demo.exception.EmailAlreadyRegisteredException;
import com.example.demo.exception.InvalidCredentialsException;
import com.example.demo.service.JwtService;
import com.example.demo.service.UserService;

@WebMvcTest(value = RegistrationController.class, properties = {
		"app.security.jwt.secret=MDEyMzQ1Njc4OTAxMjM0NTY3ODkwMTIzNDU2Nzg5MDE="
})
@Import({SecurityConfig.class, CorsConfig.class, ApiExceptionHandler.class, JwtConfig.class})
class RegistrationControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private UserService userService;

	@MockitoBean
	private JwtService jwtService;

	@Test
	void corsPreflightAllowsLocalFrontend() throws Exception {
		mockMvc.perform(options("/api/auth/login")
						.header("Origin", "http://localhost:5173")
						.header("Access-Control-Request-Method", "POST")
						.header("Access-Control-Request-Headers", "content-type,authorization"))
				.andExpect(status().isOk())
				.andExpect(header().string("Access-Control-Allow-Origin", "http://localhost:5173"));
	}

	@Test
	void corsPreflightRejectsUnconfiguredOrigin() throws Exception {
		mockMvc.perform(options("/api/auth/login")
						.header("Origin", "https://untrusted.example")
						.header("Access-Control-Request-Method", "POST"))
				.andExpect(status().isForbidden());
	}

	@Test
	void registerIsPublicAndDoesNotReturnPassword() throws Exception {
		given(userService.register("User", "user@example.com", "plain-password"))
				.willReturn(new User("User", "user@example.com", "encoded-password"));

		mockMvc.perform(post("/api/auth/register")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{"name":"User","email":"user@example.com","password":"plain-password"}
								"""))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.name").value("User"))
				.andExpect(jsonPath("$.email").value("user@example.com"))
				.andExpect(jsonPath("$.password").doesNotExist());
	}

	@Test
	void registerRejectsInvalidEmailAndMissingFields() throws Exception {
		mockMvc.perform(post("/api/auth/register")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{"name":"User","email":"not-an-email","password":"secret"}
								"""))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.message").isNotEmpty());

		mockMvc.perform(post("/api/auth/register")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{"name":"","email":"user@example.com","password":""}
								"""))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.message").isNotEmpty());

		verifyNoInteractions(userService);
	}

	@Test
	void registerReturnsConflictWhenEmailAlreadyExists() throws Exception {
		given(userService.register("User", "user@example.com", "plain-password"))
				.willThrow(new EmailAlreadyRegisteredException("user@example.com"));

		mockMvc.perform(post("/api/auth/register")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{"name":"User","email":"user@example.com","password":"plain-password"}
								"""))
				.andExpect(status().isConflict())
				.andExpect(jsonPath("$.message").value("Email is already registered: user@example.com"));
	}

	@Test
	void loginIsPublicAndReturnsUserDetailsWithoutPassword() throws Exception {
		User user = new User("User", "user@example.com", "encoded-password");
		given(userService.login("user@example.com", "plain-password")).willReturn(user);
		given(jwtService.generateToken(user)).willReturn("signed.jwt.token");

		mockMvc.perform(post("/api/auth/login")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{"email":"user@example.com","password":"plain-password"}
								"""))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.token").value("signed.jwt.token"))
				.andExpect(jsonPath("$.name").value("User"))
				.andExpect(jsonPath("$.email").value("user@example.com"))
				.andExpect(jsonPath("$.password").doesNotExist());
	}

	@Test
	void loginRejectsInvalidRequestFields() throws Exception {
		mockMvc.perform(post("/api/auth/login")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{"email":"not-an-email","password":""}
								"""))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.message").isNotEmpty());

		verifyNoInteractions(userService);
	}

	@Test
	void loginReturnsGenericUnauthorizedErrorForInvalidCredentials() throws Exception {
		given(userService.login("user@example.com", "wrong-password"))
				.willThrow(new InvalidCredentialsException());

		mockMvc.perform(post("/api/auth/login")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{"email":"user@example.com","password":"wrong-password"}
								"""))
				.andExpect(status().isUnauthorized())
				.andExpect(jsonPath("$.message").value("Invalid email or password"));
	}
}
