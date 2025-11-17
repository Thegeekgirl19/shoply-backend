package com.trishala.ecommerceApplication.controller;

import com.trishala.ecommerceApplication.dto.User;
import com.trishala.ecommerceApplication.repository.UserRepository;
import com.trishala.ecommerceApplication.service.UserService;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/api/users")
public class UserController
{

	@NonNull
	UserService userService;

	@GetMapping
	//    @RequestMapping(value = "/api/users", method = RequestMethod.GET)
	public ResponseEntity<List<User>> getAllUsers()
	{
		return ResponseEntity.ok(userService.fetchAllUsers());
	}

	@PostMapping
	public ResponseEntity<String> createUser(@RequestBody User user)
	{
		userService.addUser(user);
		return new ResponseEntity<>("User added successfully!", HttpStatus.OK);
	}

	@GetMapping("/{id}")
	public ResponseEntity<User> getUser(@PathVariable Long id)
	{
		return userService.fetchUser(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
	}

	@PutMapping("/{id}")
	public ResponseEntity<String> updateUser(@PathVariable Long id, @RequestBody User updatedUser)
	{
		if (userService.updateUser(id, updatedUser))
		{
			return new ResponseEntity<>("User has been successfully updated", HttpStatus.OK);
		}
		return ResponseEntity.notFound().build();
	}
}
