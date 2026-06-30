package com.sidlogics.post_service.service;

import com.sidlogics.post_service.entity.Post;
import com.sidlogics.post_service.entity.PostLikes;
import com.sidlogics.post_service.exception.BadRequestException;
import com.sidlogics.post_service.exception.PostNotFoundException;
import com.sidlogics.post_service.repository.PostLikesRepository;
import com.sidlogics.post_service.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@RequiredArgsConstructor
@Slf4j
public class LikesService {

    private final PostLikesRepository postLikesRepository;
    private final PostRepository postRepository;
    private final ModelMapper modelMapper;


    public void createLikeForPost(Long postId, Long userId) {
        log.info("Attempting to like the post for post id : {}", postId);
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new PostNotFoundException("Post not found by the id : "+postId));

        boolean likesExists = postLikesRepository.existsByUserIdAndPostId(userId, postId);
        if(likesExists) throw new BadRequestException("You have already liked this post");


        PostLikes postLikes = PostLikes.builder()
                .post(post)
                .userId(userId)
                .build();
        postLikesRepository.save(postLikes);
    }

    @Transactional
    public void deleteLikeForPost(Long postId, Long userId) {
        log.info("Attempting to unlike the post for post id : {}", postId);
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new PostNotFoundException("Post not found by the id : "+postId));

        boolean likesExists = postLikesRepository.existsByUserIdAndPostId(userId, postId);
        if(!likesExists) throw new BadRequestException("You have not liked this post yet!!");

        postLikesRepository.deleteByUserIdAndPostId(userId, postId);
    }
}
