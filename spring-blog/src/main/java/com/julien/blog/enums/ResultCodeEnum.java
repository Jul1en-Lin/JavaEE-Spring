package com.julien.blog.enums;


import lombok.Getter;

public enum ResultCodeEnum {
    SUCCESS(200),
    FAIL(-1);
    @Getter
    private int code;

    ResultCodeEnum(int code) {
        this.code = code;
    }
}
