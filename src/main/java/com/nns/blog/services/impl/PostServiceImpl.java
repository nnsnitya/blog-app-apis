package com.nns.blog.services.impl;

import com.nns.blog.entities.Category;
import com.nns.blog.entities.Post;
import com.nns.blog.entities.User;
import com.nns.blog.exceptions.ResourceNotFoundException;
import com.nns.blog.payloads.PostDto;
import com.nns.blog.payloads.PostResponse;
import com.nns.blog.repositories.CategoryRepository;
import com.nns.blog.repositories.PostRepository;
import com.nns.blog.repositories.UserRepository;
import com.nns.blog.services.PostService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostServiceImpl implements PostService {

    @Autowired
    private PostRepository postRepo;
    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private CategoryRepository catRepo;
    @Autowired
    private UserRepository userRepo;

    @Override
    public PostDto createPost(PostDto postDto, String userId, Long catId) {

        User user = userRepo.findByEmail(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User", "Id"+userId, 0));
        Category cat = catRepo.findById(catId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Category", "Id", catId));

        Post post = modelMapper.map(postDto, Post.class);
        post.setImageName("default.png");
        post.setAddedDate(new Date());
        post.setUser(user);
        post.setCategory(cat);

        Post savedPost = postRepo.save(post);

        return modelMapper.map(savedPost, PostDto.class);
    }

    @Override
    public PostDto updatePost(PostDto postDto, Long postId) {
        Post existingPost = postRepo.findById(postId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Post", "Post Id", postId));
        Category category = catRepo.findById(postDto.getCategory().getCategoryId()).get();
        existingPost.setTitle(postDto.getTitle());
        existingPost.setContent(postDto.getContent());
        existingPost.setImageName(postDto.getImageName());
        existingPost.setCategory(category);

        Post updatedPost = postRepo.save(existingPost);
        return modelMapper.map(updatedPost, PostDto.class);
    }

    @Override
    public void deletePost(Long postId) {
        Post post = postRepo.findById(postId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Post", "Post Id", postId));
        postRepo.delete(post);
    }

    @Override
    public PostResponse getAllPost(Integer pageNumber, Integer pageSize, String sortBy, String sortDir) {

        Sort sort = (sortDir.equalsIgnoreCase("asc")) ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        /*if(sortDir.equalsIgnoreCase("asc")) {
            sort = Sort.by(sortBy).ascending();
        } else {
            sort = Sort.by(sortBy).descending();
        }*/
        Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);

        Page<Post> postPage = postRepo.findAll(pageable);
        List<Post> pageContent = postPage.getContent();

        List<PostDto> postDtos = pageContent.stream().map((p) -> modelMapper.map(p, PostDto.class))
                .collect(Collectors.toList());

        return PostResponse.builder()
                .content(postDtos)
                .pageSize(postPage.getSize())
                .pageNumber(postPage.getNumber())
                .totalElements(postPage.getTotalElements())
                .totalPages(postPage.getTotalPages())
                .isLastPage(postPage.isLast())
                .build();
    }

    @Override
    public PostDto getPostById(Long postId) {
        Post post = postRepo.findById(postId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Post", "Post Id", postId));
        return modelMapper.map(post, PostDto.class);
    }

    @Override
    public List<PostDto> getPostByCategory(Long catId) {
        Category cat = catRepo.findById(catId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Category", "Id", catId));
        List<Post> posts = postRepo.findByCategory(cat);

        List<PostDto> postDtos = posts.stream().map((post) -> modelMapper.map(post, PostDto.class))
                .collect(Collectors.toList());
        return postDtos;
    }

    @Override
    public List<PostDto> getPostByUser(Long userId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User", "user_id", userId));
        List<Post> posts = postRepo.findByUser(user);

        List<PostDto> postDtos = posts.stream().map((post) -> modelMapper.map(post, PostDto.class))
                .collect(Collectors.toList());
        return postDtos;
    }

    @Override
    public List<PostDto> searchPosts(String keyword) {
        List<Post> posts = postRepo.findByTitleContaining(keyword);
        List<PostDto> postDtos = posts.stream().map((post) -> modelMapper.map(post, PostDto.class)).collect(Collectors.toList());
        return postDtos;
    }
}
