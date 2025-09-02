package com.nns.blog.controllers;

import com.nns.blog.constants.ApiConstants;
import com.nns.blog.constants.Code;
import com.nns.blog.payloads.CommentDto;
import com.nns.blog.services.CommentService;
import com.nns.blog.utils.RespHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(ApiConstants.VERSION1)
public class CommentController {

    @Autowired
    private CommentService commentService;

    @PostMapping(ApiConstants.CREATE_COMMENT)
    public ResponseEntity<Object> createComment(@RequestBody CommentDto commentDto, @PathVariable Long postId) {
        CommentDto createdComment = commentService.createComment(commentDto, postId);
        return RespHandler.genResp("Comment Created", HttpStatus.CREATED, createdComment, Code.SUCCESS.getCode());
    }

    @DeleteMapping(ApiConstants.DELETE_COMMENT)
    public ResponseEntity<Object> deleteComment(@PathVariable Long commentId) {
        commentService.deleteComment(commentId);
        return RespHandler.genResp("Comment Deleted", HttpStatus.OK, null, Code.SUCCESS.getCode());
    }

}
