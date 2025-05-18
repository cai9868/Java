package com.example.spingblogdemo.pojo.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NonNull;
import org.hibernate.validator.constraints.Length;

@Data
public class UserLoginRequest {
    @NotNull(message = "用户名不能为空")
    @Length(max = 20,min = 2 )
    private String username;
    @NotNull(message = "密码不能为空")
    private String password;
}
