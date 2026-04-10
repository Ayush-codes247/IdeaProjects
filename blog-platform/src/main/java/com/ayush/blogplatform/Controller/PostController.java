package com.ayush.blogplatform.Controller;

import com.ayush.blogplatform.Model.Post;
import com.ayush.blogplatform.Security.JwtUtil;
import com.ayush.blogplatform.Service.PostService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {
    private PostService postService;
    private JwtUtil  jwtUtil;

    @Autowired
    public PostController(PostService postService, JwtUtil jwtUtil) {
        this.postService = postService;
        this.jwtUtil = jwtUtil;
    }

    private String extractUsernameFromToken(String token) {
        if(token.startsWith("Bearer ")) {
            token = token.substring("Bearer ".length());
        }
        return jwtUtil.extractUsername(token);
    }

    @PostMapping
    public ResponseEntity<Post> createPost(@RequestBody @Valid Post post, @RequestHeader("Authorization") String token) {
        String username = extractUsernameFromToken(token);
        Post savedPost = postService.createPost(post, username);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedPost);
    }

    // GET /api/posts - Get all
    @GetMapping
    public ResponseEntity<List<Post>> getAllPosts() {
        return ResponseEntity.ok(postService.getAllPosts());
    }

    // GET /api/posts/{id} - Get by ID
    @GetMapping("/{id}")
    public ResponseEntity<Post> getPostById(@PathVariable Long id) {
        Post post = postService.getPostById(id);
        if (post == null) {return ResponseEntity.notFound().build();}
        return  ResponseEntity.ok(post);
    }

    // PUT /api/posts/{id} - Update
    @PutMapping("/{id}")
    public ResponseEntity<Post> updatePost(@PathVariable Long id, @RequestBody @Valid Post updatedPost, @RequestHeader("Authorization") String token) {
        // Your code
        String username = extractUsernameFromToken(token);
        Post updated = postService.updatePost(id, updatedPost, username);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/posts/{id} - Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost(@PathVariable Long id, @RequestHeader("Authorization")  String token) {
        // Your code
        String username =  extractUsernameFromToken(token);
        postService.deletePost(id, username);
        return ResponseEntity.noContent().build();
    }

    // GET /api/posts/user/{username} - Get by author
    @GetMapping("/user/{username}")
    public ResponseEntity<List<Post>> getPostsByUser(@PathVariable String username) {
        // Your code
        List<Post> posts = postService.getPostsByAuthor(username);
        return ResponseEntity.ok(posts);
    }
}

