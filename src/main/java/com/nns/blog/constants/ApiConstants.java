package com.nns.blog.constants;

public class ApiConstants {
    private ApiConstants() {
        throw new AssertionError("No instances for this!");
    }

    public static final String VERSION1 = "/api/v1";
    public static final String SAVE_USER = "/save/user";
    public static final String USER_LIST = "/user/list";
    public static final String TEST = "/test";
    public static final String LOGOUT = "/logout";

    public static final String UPLOAD_IMAGE = "/image/upload";
    public static final String DOWNLOAD_IMAGE = "/image";

    public static final String CREATE_COMMENT = "/post/{postId}/comments";
    public static final String DELETE_COMMENT = "/comments/{commentId}";


    public static final String USER_AUTH = "/api/v1/auth";
    public static final String USER_LOGIN = "/login";
    public static final String USER_REGISTER = "/register";


}
