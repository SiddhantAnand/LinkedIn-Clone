package com.sidlogics.post_service.controller;

import com.sidlogics.post_service.auth.UserContextHolder;
import com.sidlogics.post_service.dto.PostDto;
import com.sidlogics.post_service.dto.PostRequestDto;
import com.sidlogics.post_service.service.PostService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/core")
public class PostController {

    private PostService postService;

    @PostMapping
    public ResponseEntity<PostDto> createPosts(@RequestBody PostRequestDto postRequestDto){
        Long userId = UserContextHolder.getCurrentUserId();
        PostDto post = postService.createPost(postRequestDto, userId);
        return ResponseEntity.ok(post);
    }

    @GetMapping("/{postId}")
    public ResponseEntity<PostDto> getPostsByPostId(@PathVariable Long postId){
        PostDto post = postService.getPostByPostId(postId);
        return ResponseEntity.ok(post);
    }

    @GetMapping("/user")
    public ResponseEntity<PostDto> getPostsByUserId(){
        Long userId = UserContextHolder.getCurrentUserId();
        PostDto post = postService.getPostByUserId(userId);
        return ResponseEntity.ok(post);
    }
}
