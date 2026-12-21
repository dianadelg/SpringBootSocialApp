package com.example.socialapp.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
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
	public List<PostResponse> getPosts(@RequestParam(value = "userId", required = false) Long userId) {
		// added RequestParam or a query param -- so we can get all posts by specific
		// userid - like mixing and matching
		// post and user.
		// rquired false means the client can still request /posts without providing a
		// userid
		/*
		 * This allows someone to view existing posts
		 */
		// Retrieve our internal Post objects from the service.
		List<Post> posts;
		
		if(userId==null) {
			posts = postService.getPosts();
		}else {
			posts = postService.getPostsByUserId(userId);
		}

		// Create a list to hold our outgoing response DTOs.
		List<PostResponse> responses = new ArrayList<>();

		// Convert each internal Post into a PostResponse.
		for (Post post : posts) {
			PostResponse response = new PostResponse(post.getId(), post.getUserId(), post.getContent());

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
		Post newPost = this.postService.createPost(request.getUserId(), request.getContent());

		if(newPost == null) {
			return ResponseEntity.status(404).build();
		}
		
		// TODO: Convert the returned Post into a PostResponse
		PostResponse postResponse = new PostResponse(newPost.getId(), newPost.getUserId(), newPost.getContent());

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

	// get with placeholder -- to get an individual post by post id
	@GetMapping("/posts/{id}")
	public ResponseEntity<PostResponse> getPostById(@PathVariable("id") Long id) { // do this so Spring doesn't have to
																					// infer parameter name
		// TODO: retrieve the post using our injected service
		Post requestedPost = postService.getPostById(id);
		// TODO: if post is null, return 404
		if (requestedPost == null) {
			return ResponseEntity.notFound().build();
			// if we do not check if null, when we do requestedPost.getId() --> would throw
			// an error because we are trying to
			// call a method on a null object. Values themselves can be null but not the
			// object itself
		}

		// TODO: convert post into a post response
		// TODO: Convert the returned Post into a PostResponse
		PostResponse postResponse = new PostResponse(requestedPost.getId(), requestedPost.getUserId(),
				requestedPost.getContent());
		// TODO: return 200 OK with the response DTO
		return ResponseEntity.ok(postResponse);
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

//	Path variable: What resource do I want?
//	Query parameter: How do I want the results filtered, sorted or presented?
}
