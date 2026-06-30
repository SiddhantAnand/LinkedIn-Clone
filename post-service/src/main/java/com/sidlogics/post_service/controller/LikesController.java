package com.sidlogics.post_service.controller;

import com.sidlogics.post_service.auth.UserContextHolder;
import com.sidlogics.post_service.service.LikesService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/likes")
@RequiredArgsConstructor
public class LikesController {

    private final LikesService likesService;

    @PostMapping("/{postId}")
    public ResponseEntity<Void> createLikeForPost(@PathVariable Long postId){
        Long userId = UserContextHolder.getCurrentUserId();
        likesService.createLikeForPost(postId, userId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{postId}")
    public ResponseEntity<Void> unlikeThePost(@PathVariable Long postId){
        Long userId = UserContextHolder.getCurrentUserId();
        likesService.deleteLikeForPost(postId, userId);
        return ResponseEntity.noContent().build();
    }


}
