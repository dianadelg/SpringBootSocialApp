package com.example.socialapp.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.socialapp.model.Post;
import com.example.socialapp.service.PostService;

import com.example.socialapp.dto.PostResponse;

@RestController
public class PostController {
	
	/*
	 * The controller depends on PostService.
	 * final means this field cannot be reassigned
	 * after it has been initialized.
	 */
	private final PostService postService;

	/*
	 * Spring calls this constructor when it creates
	 * the PostController bean.
	 *
	 * Spring supplies the PostService bean
	 * as the constructor argument.
	 */
	public PostController(PostService postService) {
	    this.postService = postService;
	}
	
	/*
	 * Handles HTTP GET requests to /posts.
	 * Returns a list of Post objects.
	 * 
	 * This is to view posts, but what if we want to create a new post?
	 * Right now, we need an endpoint to do that
	 */
	@GetMapping("/posts")
	public List<PostResponse> getPosts() {
	    /*
		 * This allows someone to view existing posts
	     */
		// Retrieve our internal Post objects from the service.
		List<Post> posts = postService.getPosts();

		// Create a list to hold our outgoing response DTOs.
		List<PostResponse> responses = new ArrayList<>();
		
		// Convert each internal Post into a PostResponse.
		for (Post post : posts) {
			PostResponse response = new PostResponse(
			post.getId(),
			post.getAuthor(),
			post.getContent());

			responses.add(response);
		}		

		// Return only the DTOs to the client.
		return responses;
	}

	//we use a response DTO whenever we want to control the data we expose to the client. So we can use this as our returns for both our GET and POST methods
	//mental note: models for internal operations, DTOs for exchanging information

	//this allows someone to create a post
	@PostMethod("/posts")
	public PostResponse createPost(
		@RequestBody CreatePostRequest request
	){

	}
}
