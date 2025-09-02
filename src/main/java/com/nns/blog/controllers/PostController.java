package com.nns.blog.controllers;

import com.nns.blog.constants.ApiConstants;
import com.nns.blog.constants.AppConstants;
import com.nns.blog.constants.Code;
import com.nns.blog.payloads.PostDto;
import com.nns.blog.payloads.PostResponse;
import com.nns.blog.services.FileService;
import com.nns.blog.services.PostService;
import com.nns.blog.utils.RespHandler;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@RestController
@RequestMapping(ApiConstants.VERSION1+"/posts")
public class PostController {

    @Autowired
    private PostService postService;
    @Autowired
    private FileService fileService;

    @Value("${project.image}")
    private String path;

    RestTemplate restTemplate;

    //create
    @PostMapping("/user/{userId}/category/{catId}")
    public ResponseEntity<?> createPost(@RequestBody PostDto postDto,
                                        @PathVariable String userId,
                                        @PathVariable Long catId) {
        PostDto createPostDto = postService.createPost(postDto, userId, catId);
        return RespHandler.genResp("Post created", HttpStatus.CREATED, createPostDto, Code.SUCCESS.getCode());
    }

    //get by user
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getPostByUser(@PathVariable Long userId) {
        List<PostDto> postsByUser = postService.getPostByUser(userId);
        return RespHandler.genResp("",HttpStatus.OK, postsByUser, Code.SUCCESS.getCode());
    }


    //get by category
    @GetMapping("/category/{catId}")
    public ResponseEntity<?> getPostByCategory(@PathVariable Long catId) {
        List<PostDto> postsByCategory = postService.getPostByCategory(catId);
        return RespHandler.genResp("",HttpStatus.OK, postsByCategory, Code.SUCCESS.getCode());
    }

    //get All posts
    @GetMapping("/")
    public ResponseEntity<?> getAllPost(
            @RequestParam(value = "pageNumber", defaultValue = AppConstants.PAGE_NUMBER, required = false) Integer pageNumber,
            @RequestParam(value = "pageSize", defaultValue = AppConstants.PAGE_SIZE, required = false) Integer pageSize,
            @RequestParam(value = "sortBy", defaultValue = AppConstants.SORT_BY, required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = AppConstants.SORT_DIR, required = false) String sortDir) {
        PostResponse allPost = postService.getAllPost(pageNumber, pageSize, sortBy, sortDir);
        return RespHandler.genResp("All Posts", HttpStatus.OK, allPost, Code.SUCCESS.getCode());
    }

    //get Post detais by Id
    @GetMapping("/{postId}")
    public ResponseEntity<?> getPostById(@PathVariable Long postId) {
        return RespHandler.genResp("All Posts", HttpStatus.OK, postService.getPostById(postId), Code.SUCCESS.getCode());
    }

    //delete post
    @DeleteMapping("/{postId}")
    public ResponseEntity<?> deletePost(@PathVariable Long postId) {
        postService.deletePost(postId);
        return RespHandler.genResp("Post deleted", HttpStatus.OK, null, Code.SUCCESS.getCode());
    }

    //update post
    @PutMapping("/{postId}")
    public ResponseEntity<?> updatePost(@RequestBody PostDto postDto, @PathVariable Long postId) {
        PostDto updatedPostDto = postService.updatePost(postDto, postId);
        return RespHandler.genResp("Post Updated", HttpStatus.OK, updatedPostDto, Code.SUCCESS.getCode());
    }

    //search
    @GetMapping("/search/{keyword}")
    public ResponseEntity<Object> searchPostByTitle(
            @PathVariable String keyword) {
        List<PostDto> result = postService.searchPosts(keyword);

        return RespHandler.genResp("Search Result", HttpStatus.OK, result, Code.SUCCESS.getCode());
    }

    //post image upload
    @PostMapping(ApiConstants.UPLOAD_IMAGE+"/{postId}")
    public ResponseEntity<Object> uploadPostImage(@RequestParam("image") MultipartFile image,
                                                  @PathVariable Long postId) throws IOException {
        PostDto postDto = postService.getPostById(postId);
        String fileName = fileService.uploadImage(path, image);
        postDto.setImageName(fileName);
        PostDto updatePost = postService.updatePost(postDto, postId);

        return RespHandler.genResp("Image uploaded", HttpStatus.OK, updatePost, Code.SUCCESS.getCode());
    }

    //method to serve files
    @GetMapping(value = ApiConstants.DOWNLOAD_IMAGE+"/{imageName}", produces = MediaType.IMAGE_JPEG_VALUE)
    public void downloadImage(@PathVariable("imageName") String imageName,
                                                HttpServletResponse response) throws IOException {
        InputStream resource = fileService.getResource(path, imageName);
        response.setContentType(MediaType.IMAGE_JPEG_VALUE);
        StreamUtils.copy(resource, response.getOutputStream());
    }
}
