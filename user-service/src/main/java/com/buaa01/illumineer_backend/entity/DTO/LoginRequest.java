package com.buaa01.illumineer_backend.entity.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 用户登录请求 DTO
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "用户登录请求")
public class LoginRequest {

    @Schema(description = "用户名", example = "john_doe")
    private String username;

    @Schema(description = "密码", example = "password123")
    private String password;
}
