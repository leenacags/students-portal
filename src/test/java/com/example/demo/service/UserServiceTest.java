package com.example.demo.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.example.demo.entity.User;
import com.example.demo.exception.EmailAlreadyRegisteredException;
import com.example.demo.exception.InvalidCredentialsException;
import com.example.demo.repository.UserRepository;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

	@Mock
	private UserRepository userRepository;

	private BCryptPasswordEncoder passwordEncoder;
	private UserService userService;

	@BeforeEach
	void setUp() {
		passwordEncoder = new BCryptPasswordEncoder();
		userService = new UserService(userRepository, passwordEncoder);
	}

	@Test
	void registerNormalizesEmailAndStoresEncodedPassword() {
		when(userRepository.existsByEmail("user@example.com")).thenReturn(false);
		when(userRepository.save(org.mockito.ArgumentMatchers.any(User.class)))
				.thenAnswer(invocation -> invocation.getArgument(0));

		userService.register(" User ", " USER@Example.COM ", "plain-password");

		ArgumentCaptor<User> userCaptor = ArgumentCaptor.forClass(User.class);
		verify(userRepository).save(userCaptor.capture());
		User savedUser = userCaptor.getValue();
		assertEquals("User", savedUser.getName());
		assertEquals("user@example.com", savedUser.getEmail());
		assertTrue(passwordEncoder.matches("plain-password", savedUser.getPassword()));
		assertNotEquals("plain-password", savedUser.getPassword());
	}

	@Test
	void registerRejectsAnExistingEmail() {
		when(userRepository.existsByEmail("user@example.com")).thenReturn(true);

		assertThrows(EmailAlreadyRegisteredException.class,
				() -> userService.register("User", "user@example.com", "plain-password"));

		verify(userRepository, never()).save(org.mockito.ArgumentMatchers.any(User.class));
	}

	@Test
	void loginFindsUserCaseInsensitivelyAndVerifiesEncodedPassword() {
		String encodedPassword = passwordEncoder.encode("plain-password");
		User registeredUser = new User("User", "user@example.com", encodedPassword);
		when(userRepository.findByEmail("user@example.com")).thenReturn(Optional.of(registeredUser));

		User loggedInUser = userService.login(" USER@Example.COM ", "plain-password");

		assertEquals(registeredUser, loggedInUser);
		verify(userRepository).findByEmail("user@example.com");
	}

	@Test
	void loginRejectsUnknownEmailAndIncorrectPassword() {
		when(userRepository.findByEmail("missing@example.com")).thenReturn(Optional.empty());
		when(userRepository.findByEmail("user@example.com"))
				.thenReturn(Optional.of(new User("User", "user@example.com", passwordEncoder.encode("correct-password"))));

		assertThrows(InvalidCredentialsException.class,
				() -> userService.login("missing@example.com", "any-password"));
		assertThrows(InvalidCredentialsException.class,
				() -> userService.login("user@example.com", "wrong-password"));
	}
}
