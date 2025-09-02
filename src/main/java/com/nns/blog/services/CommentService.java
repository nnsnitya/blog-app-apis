package com.nns.blog.services;

import com.nns.blog.entities.Comment;
import com.nns.blog.payloads.CommentDto;

public interface CommentService {

    CommentDto createComment(CommentDto commentDto, Long postId);

    void deleteComment(Long commentId);
}
