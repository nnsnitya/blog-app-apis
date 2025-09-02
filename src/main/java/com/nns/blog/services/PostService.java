package com.nns.blog.services;

import com.nns.blog.payloads.PostDto;
import com.nns.blog.payloads.PostResponse;

import java.util.List;

public interface PostService {

    //create
    PostDto createPost(PostDto postDto, String userId, Long catId);

    //update
    PostDto updatePost(PostDto postDto, Long postId);

    //delete
    void deletePost(Long postId);

    //get All posts
    PostResponse getAllPost(Integer pageNum, Integer pageSize, String sortBy, String sortDir);

    //get Single post
    PostDto getPostById(Long postId);

    //get All posts by category
    List<PostDto> getPostByCategory(Long catId);

    //get All posts by user
    List<PostDto> getPostByUser(Long userId);

    //search posts
    List<PostDto> searchPosts(String keyword);

}
