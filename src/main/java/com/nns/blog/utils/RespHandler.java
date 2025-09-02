package com.nns.blog.utils;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.HashMap;
import java.util.Map;

public class RespHandler {
    public static ResponseEntity<Object> genResp(String message, HttpStatus status, Object responseObj, Integer code) {
        Map<String, Object> map = new HashMap<>();
        map.put("message", message);
        map.put("status", status);
        map.put("data", responseObj);
        map.put("statusCode", code);
        return new ResponseEntity<>(map, status);
    }
}

