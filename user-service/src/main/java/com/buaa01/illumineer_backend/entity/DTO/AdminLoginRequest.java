package com.buaa01.illumineer_backend.entity.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 管理员登录请求 DTO
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "管理员登录请求")
public class AdminLoginRequest {

    @Schema(description = "管理员用户名", example = "admin")
    private String username;

    @Schema(description = "管理员密码", example = "adminPassword123")
    private String password;
}
