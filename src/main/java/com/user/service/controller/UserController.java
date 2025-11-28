package com.user.service.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.user.service.dto.ResponseDto;
import com.user.service.entity.User;
import com.user.service.service.UserService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("api/users")
@AllArgsConstructor
public class UserController {

	private UserService userService;

	@PostMapping(value = "/myEndpoint", consumes = MediaType.TEXT_PLAIN_VALUE)
	public ResponseEntity<User> saveUser(@RequestBody User user) {
		User savedUser = userService.saveUser(user);
		return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
	}

	@GetMapping("{id}")
	public ResponseEntity<ResponseDto> getUser(@PathVariable("id") Long userId) {
		ResponseDto responseDto = userService.getUser(userId);
		return ResponseEntity.ok(responseDto);
	}
	@GetMapping()
	public String getUser() {

		return "hello";
	}
	
}