package com.ayush.blogplatform.Repository;

import com.ayush.blogplatform.Model.Post;
import com.ayush.blogplatform.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
    List<Post> findByAuthor(User author);
}
