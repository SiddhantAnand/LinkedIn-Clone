package com.sidlogics.post_service.service;

import com.sidlogics.post_service.clients.ConnectionClient;
import com.sidlogics.post_service.dto.PersonDto;
import com.sidlogics.post_service.dto.PostDto;
import com.sidlogics.post_service.dto.PostRequestDto;
import com.sidlogics.post_service.entity.Post;
import com.sidlogics.post_service.exception.PostNotFoundException;
import com.sidlogics.post_service.repository.PostRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;
    private final ModelMapper modelMapper;
    private final ConnectionClient connectionClient;


    public PostDto createPost(PostRequestDto postRequestDto, Long userId) {
        log.info("Attempting to create a post");
        Post post = modelMapper.map(postRequestDto, Post.class);
        post.setUserId(userId);
        post = postRepository.save(post);
        return modelMapper.map(post, PostDto.class);
    }

    public PostDto getPostByPostId(Long postId) {
        log.info("Fetching the post with post Id : {}", postId);
        Post post = postRepository
                .findById(postId)
                .orElseThrow(() -> new PostNotFoundException("Post not found with id : " + postId));

        List<PersonDto> firstConnections = connectionClient.getFirstConnection();

        return modelMapper.map(post, PostDto.class);

    }

    public PostDto getPostByUserId(Long userId) {
        log.info("Fetching the post with user Id : {}", userId);
        Post post = postRepository
                .findByUserId(userId)
                .orElseThrow(() -> new PostNotFoundException("Post not found with user id : " + userId));

        return modelMapper.map(post, PostDto.class);

    }
}
