package com.nns.blog.exceptions;

import com.nns.blog.constants.Code;
import com.nns.blog.utils.RespHandler;
import jakarta.el.MethodNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.multipart.MultipartException;
import org.springframework.web.multipart.support.MissingServletRequestPartException;

import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<?> resoureNotFoundExceptionHandler(ResourceNotFoundException ex) {
        String message = ex.getMessage();
        return RespHandler.genResp(message, HttpStatus.NOT_FOUND, null, Code.FAILED.getCode());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleMethodArgsNotValidException(MethodArgumentNotValidException ex) {
        Map<String, String> resp = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String message = error.getDefaultMessage();
            resp.put(fieldName, message);
        });
//        Object obj = resp;
        return RespHandler.genResp("MethodArgumentNotValidException", HttpStatus.BAD_REQUEST, resp, Code.FAILED.getCode());
    }
    @ExceptionHandler(MethodNotFoundException.class)
    public ResponseEntity<?> methodNotFoundException(MethodNotFoundException ex) {
        log.error("Global Exception occured..");
        return RespHandler.genResp("MethodNotFoundException", HttpStatus.INTERNAL_SERVER_ERROR, null, Code.FAILED.getCode());
    }
    @ExceptionHandler(MissingServletRequestPartException.class)
    public ResponseEntity<?> missingServletRequestPartException(MissingServletRequestPartException ex) {
        log.error("Global Exception occured..");
        return RespHandler.genResp("MissingServletRequestPartException", HttpStatus.INTERNAL_SERVER_ERROR, null, Code.FAILED.getCode());
    }
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<?> httpRequestMethodNotSupportedException(HttpRequestMethodNotSupportedException ex) {
        log.error("Global Exception occured..");
        return RespHandler.genResp("HttpRequestMethodNotSupportedException", HttpStatus.INTERNAL_SERVER_ERROR, null, Code.FAILED.getCode());
    }
    @ExceptionHandler(MultipartException.class)
    public ResponseEntity<?> handleMultipartException(MultipartException ex) {
        log.error("Multipart error: {}", ex.getMessage());
        return RespHandler.genResp("File upload error: " + ex.getMessage(), HttpStatus.BAD_REQUEST, null, Code.FAILED.getCode());
    }
    @ExceptionHandler(FileNotFoundException.class)
    public ResponseEntity<?> fileNotFoundException(FileNotFoundException ex) {
        log.error("Multipart error: {}", ex.getMessage());
        return RespHandler.genResp("FileNotFoundException: " + ex.getMessage(), HttpStatus.BAD_REQUEST, null, Code.FAILED.getCode());
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleAllExceptions(Exception ex) {
//        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                .body("Unexpected error: " + ex.getMessage());
        log.error("Unhandled exception: {} - {}", ex.getClass().getName(), ex.getMessage(), ex);
        log.error("Global Exception occured..");
        return RespHandler.genResp("Unexpected error", HttpStatus.INTERNAL_SERVER_ERROR, null, Code.FAILED.getCode());
    }
}
