package com.bite.com.book.entity;

import com.bite.com.book.enums.ResultCodeEnum;
import lombok.Data;

/**
 * 统一响应结果封装类
 * 包含状态码、错误信息和数据，用于规范 API 响应格式
 */
@Data
public class Result<T> {
    private Integer code; //-1 未登录   -2 参数错误   200 成功  -100 程序异常
    private String errMsg;
    private T data;// 存放数据

    public static<T> Result<T> success(T data) {
        Result<T> result= new Result<T>();
        result.setCode(ResultCodeEnum.SUCCESS.getCode());
        result.setErrMsg("");
        result.setData(data);
        return result;
    }

    public static <T> Result<T> unLogin(){
        Result<T> result= new Result<T>();
        result.setCode(ResultCodeEnum.UNLOGIN.getCode());
        result.setErrMsg(ResultCodeEnum.UNLOGIN.getMessage());
        return result;
    }

    public static <T> Result<T> fail(String errMsg) {
        Result<T> result = new Result<>();
        result.setCode(ResultCodeEnum.FAIL.getCode());
        result.setErrMsg(errMsg);
        return result;
    }
}
