package com.example.demo1.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo1.domain.User;
import com.example.demo1.repository.UserRepository;

@SpringBootTest
@Transactional
public class UserServiceTest {

	@Autowired
	private UserService userService;
	@Autowired
	private UserRepository userRepository;

	@Test
	@DisplayName("User Save Test")
	void testSaveUser() {
		User newUser = new User("testuser", "password123", "test@example.com");

		User savedUser = userService.saveUser(newUser);

		assertNotNull(savedUser);
		assertNotNull(savedUser.getId());
		assertEquals("testuser", savedUser.getUsername());

		Optional<User> foundUserOptional = userRepository.findById(savedUser.getId());
		assertTrue(foundUserOptional.isPresent());

		User foundUser = foundUserOptional.get();
		assertEquals("testuser", foundUser.getUsername());
		assertEquals("test@example.com", foundUser.getEmail());

	}
}
