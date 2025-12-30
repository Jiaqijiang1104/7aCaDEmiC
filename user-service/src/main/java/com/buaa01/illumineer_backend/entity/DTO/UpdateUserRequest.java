package com.buaa01.illumineer_backend.entity.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * 用户信息更新请求 DTO
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "用户信息更新请求")
public class UpdateUserRequest {

    @Schema(description = "用户ID", example = "1")
    private Integer uid;

    @Schema(description = "用户昵称", example = "new_nickname")
    private String nickName;

    @Schema(description = "用户描述", example = "My description")
    private String description;

    @Schema(description = "真实姓名", example = "John Doe")
    private String name;

    @Schema(description = "性别（0女 1男 2未知）", example = "1")
    private Integer gender;

    @Schema(description = "所在机构", example = "Beijing University")
    private String institution;

    @Schema(description = "其他更新字段", example = "{\"avatar\": \"url\", \"background\": \"url\"}")
    private Map<String, Object> otherFields;
}
