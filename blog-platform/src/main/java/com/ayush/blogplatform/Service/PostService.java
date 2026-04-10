package com.ayush.blogplatform.Service;

import com.ayush.blogplatform.Model.Post;
import com.ayush.blogplatform.Model.User;
import com.ayush.blogplatform.Repository.PostRepository;
import com.ayush.blogplatform.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {
    private PostRepository postRepository;
    private UserRepository userRepository;
    @Autowired
    public PostService(PostRepository postRepository,  UserRepository userRepository) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    public Post createPost(Post post, String username) {
        User user;
        if(userRepository.findByUsername(username).isPresent()){
            user = userRepository.findByUsername(username).get();
        }else{
            throw new UserNotFoundException("User doesn't exist!");
        }
        post.setAuthor(user);
        postRepository.save(post);
        return post;
    }

    public List<Post> getAllPosts(){
        return postRepository.findAll();
    }

    public Post getPostById(Long id){
        if(postRepository.findById(id).isPresent()){
            return postRepository.findById(id).get();
        }else{
            return null;
        }
    }

    public Post updatePost(Long id, Post updatedPost, String username) {
        Post post;
        if(postRepository.findById(id).isPresent()){
            post = postRepository.findById(id).get();
        }else{
            throw new PostNotFoundException("Post doesn't exist!");
        }
        if(!post.getAuthor().getUsername().equals(username)){
            throw new UnauthorizedException("You are not authorized to update this post!");
        }
        post.setTitle(updatedPost.getTitle());
        post.setContent(updatedPost.getContent());

        return postRepository.save(post);
    }

    public boolean deletePost(Long id, String username) {
        Post post;
        if(postRepository.findById(id).isPresent()){
            post = postRepository.findById(id).get();
        }else{
            throw new PostNotFoundException("Post doesn't exist!");
        }
        if(!post.getAuthor().getUsername().equals(username)){
            throw new UnauthorizedException("You are not authorized to delete this post!");
        }
        postRepository.deleteById(id);
        return true;
    }

    public List<Post> getPostsByAuthor(String username) {
        User user;
        if(userRepository.findByUsername(username).isPresent()){
            user = userRepository.findByUsername(username).get();
        }else{
            throw new UserNotFoundException("User doesn't exist!");
        }
        return postRepository.findByAuthor(user);
    }
}
