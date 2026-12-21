package com.example.demo.service;

import java.util.Locale;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.entity.User;
import com.example.demo.exception.EmailAlreadyRegisteredException;
import com.example.demo.exception.InvalidCredentialsException;
import com.example.demo.repository.UserRepository;

@Service
public class UserService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;

	public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}

	@Transactional
	public User register(String name, String email, String password) {
		String normalizedEmail = email.trim().toLowerCase(Locale.ROOT);
		if (userRepository.existsByEmail(normalizedEmail)) {
			throw new EmailAlreadyRegisteredException(normalizedEmail);
		}

		User user = new User(name.trim(), normalizedEmail, passwordEncoder.encode(password));
		return userRepository.save(user);
	}

	@Transactional(readOnly = true)
	public User login(String email, String password) {
		String normalizedEmail = email.trim().toLowerCase(Locale.ROOT);
		User user = userRepository.findByEmail(normalizedEmail)
				.filter(registeredUser -> passwordEncoder.matches(password, registeredUser.getPassword()))
				.orElseThrow(InvalidCredentialsException::new);
		return user;
	}
}
