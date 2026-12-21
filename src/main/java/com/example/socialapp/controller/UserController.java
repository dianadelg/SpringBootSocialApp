package com.example.socialapp.controller;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.socialapp.dto.CreateUserRequest;
import com.example.socialapp.dto.UserResponse;
import com.example.socialapp.model.Post;
import com.example.socialapp.model.User;
import com.example.socialapp.service.UserService;

@RestController
public class UserController {

	private final UserService userService;
	
	public UserController(UserService userService) {
		this.userService = userService;
	}
	
	@GetMapping("/users")
	public List<UserResponse> getUsers() {
		/*
		 * This allows someone to view existing users
		 */
		// Retrieve our internal User objects from the service.
		List<User> users = userService.getUsers();

		// Create a list to hold our outgoing response DTOs.
		List<UserResponse> responses = new ArrayList<>();

		// Convert each internal User into a UserResponse.
		for (User user : users) {
			UserResponse response = new UserResponse(user.getUserId(), user.getFirstName(), user.getLastName(), user.getUsername());

			responses.add(response);
		}
		// Return only the DTOs to the client.
		return responses;
	}
	
	//get with placeholder -- to get an individual user by id
	@GetMapping("/users/{userId}")
	public ResponseEntity<UserResponse> getUserById(
	        @PathVariable("userId") Long userId) { //do this so Spring doesn't have to infer parameter name
	    // TODO: retrieve the user using our injected service
		User requestedUser = userService.getUserById(userId);
		//TODO: if user is null, return 404
		if(requestedUser == null) {
			return ResponseEntity.notFound().build();
		}
		
		//TODO: convert user into a user response
		// TODO: Convert the returned User into a UserResponse
		UserResponse userResponse = new UserResponse(requestedUser.getUserId(), requestedUser.getFirstName(), requestedUser.getLastName(), requestedUser.getUsername());
		//TODO: return 200 OK with the response DTO
		return ResponseEntity.ok(userResponse);
	}
	
	// this allows someone to create a User
		@PostMapping("/users")
		public ResponseEntity<UserResponse> createUser(@RequestBody CreateUserRequest request) {
			// TODO: Call our existing service method
			User newUser = this.userService.createUser(request.getFirstName(),request.getLastName(), request.getUsername(), request.getEmail());
			//we do not include userid because it gets generated in the createUser method of the service!!
			
			// TODO: Convert the returned User into a UserResponse
			UserResponse userResponse = new UserResponse(newUser.getUserId(), newUser.getFirstName(), newUser.getLastName(), newUser.getUsername());
			//but we do include userId here because this is constructing the response
			// TODO: Return the UserResponse
			URI location = URI.create("/users/" + newUser.getUserId());

			// Return HTTP 201, Location header and response body
			return ResponseEntity.created(location).body(userResponse);
		}
		
		//NOTICE our DTO for response excludes the email, because we do not want people seeing that
}
