package com.example.socialapp.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.socialapp.model.Post;
import com.example.socialapp.service.PostService;
import com.example.socialapp.dto.CreatePostRequest;
import com.example.socialapp.dto.PostResponse;

import java.net.URI;
import org.springframework.http.ResponseEntity;

@RestController
public class PostController {

	/*
	 * The controller depends on PostService. final means this field cannot be
	 * reassigned after it has been initialized.
	 */
	private final PostService postService;

	/*
	 * Spring calls this constructor when it creates the PostController bean.
	 *
	 * Spring supplies the PostService bean as the constructor argument.
	 */
	public PostController(PostService postService) {
		this.postService = postService;
	}

	/*
	 * Handles HTTP GET requests to /posts. Returns a list of Post objects.
	 * 
	 * This is to view posts, but what if we want to create a new post? Right now,
	 * we need an endpoint to do that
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
			PostResponse response = new PostResponse(post.getId(), post.getAuthor(), post.getContent());

			responses.add(response);
		}

		// Return only the DTOs to the client.
		return responses;
	}

	// we use a response DTO whenever we want to control the data we expose to the
	// client. So we can use this as our returns for both our GET and POST methods
	// mental note: models for internal operations, DTOs for exchanging information

	// this allows someone to create a post
	@PostMapping("/posts")
	public ResponseEntity<PostResponse> createPost(@RequestBody CreatePostRequest request) {
		// @RequestBody tells Spring to take the incoming HTTP request body and
		// deserialize its JSON
		// into our Java request object
		// we do this to get from CreatePostRequest --> controller intercepts and
		// transforms so we can make Post object
		// TODO: Call our existing service method
		Post newPost = this.postService.createPost(request.getAuthor(), request.getContent());

		// TODO: Convert the returned Post into a PostResponse
		PostResponse postResponse = new PostResponse(newPost.getId(), newPost.getAuthor(), newPost.getContent());

		// TODO: Return the PostResponse
		// return postResponse; //by default, 200. But we want it to be more
		// descriptive. Enter response entity!!
		// Identify the location of the newly created resource
		URI location = URI.create("/posts/" + newPost.getId());

		// Return HTTP 201, Location header and response body
		return ResponseEntity.created(location).body(postResponse);
		// Think of it like an envelope. Our PostResponse DTO is the letter inside,
		// while ResponseEntity lets us control the additional information accompanying
		// that letter.
		// HTTP status code, http headers, the response body
		// location header (what we have added) -- This tells the client where the newly
		// created resource is located.
		// ReponseEntity wraps postResponse - ResponseEntity<PostResponse> represents an
		// HTTP response whose body is a PostResponse

	}

	/*
	 * Controller:
	 *
	 * The controller sits at the boundary between external HTTP communication and
	 * our internal application logic.
	 *
	 * Incoming: JSON -> Request DTO -> Controller -> Service
	 *
	 * Outgoing: Service -> Model -> Controller -> Response DTO -> JSON
	 *
	 * The controller translates between the external API contract and our internal
	 * application objects.
	 *
	 * It delegates business operations to the service rather than implementing all
	 * the logic itself.
	 */

	/*
	 * - PostService cares whether the post was successfully created. -
	 * PostController cares how that outcome is communicated over HTTP. -
	 * PostResponse cares what information is exposed to the client. -
	 * ResponseEntity lets us construct the HTTP response itself.
	 */
}
