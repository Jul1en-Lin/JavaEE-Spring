package com.julien.blog.entity.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

@Data
public class BlogInfoRequest {
    @NotNull(message = "id不能未空")
    private Integer userId;
    @NotBlank(message = "标题不能为空")
    @Length(min = 1,max = 20,message = "标题长度不合法")
    private String title;
    @NotBlank(message = "内容不能为空")
    private String content;
}
