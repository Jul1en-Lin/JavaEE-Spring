package com.julien.blog.entity.Request;

import jakarta.annotation.Nonnull;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserLoginRequest {
    // 再Controller 中加 @Valid 即可自动校验
    @NotBlank(message = "用户名不能为空")
    @Size(max = 20,message = "用户名长度不能超过20字符")
    private String userName;

    @NotBlank(message = "密码不能为空")
    @Size(min = 6,max = 20, message = "密码长度不能少于6且大于20字符")
    private String password;
}
