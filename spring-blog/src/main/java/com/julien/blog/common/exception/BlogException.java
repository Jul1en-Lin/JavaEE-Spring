package com.julien.blog.common.exception;

/**
 * 自定义异常，便于捕获
 */
public class BlogException extends RuntimeException {

    private Integer code;

    public BlogException(String message) {
        super(message);  // 关键：把 message 传给父类，这样 getMessage() 才能拿到
    }

    public BlogException(Integer code, String message) {
        super(message);
        this.code = code;
    }

    public Integer getCode() {
        return code;
    }
}
