package com.julien.blog.entity.response;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.util.Date;

/**
 * 返回部分用户信息，用于博客详情页
 */
@Data
public class UserInfoResponse {
    private Integer id;
    private String userName;
    private String githubUrl;
}
