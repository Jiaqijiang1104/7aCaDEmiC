package com.buaa01.illumineer_backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;
import com.buaa01.illumineer_backend.entity.CustomResponse;
import com.buaa01.illumineer_backend.entity.DTO.RegisterRequest;
import com.buaa01.illumineer_backend.entity.DTO.LoginRequest;
import com.buaa01.illumineer_backend.entity.DTO.AdminLoginRequest;
import com.buaa01.illumineer_backend.service.user.UserAccountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "用户账户管理", description = "用户注册、登录、退出等账户相关接口")
public class UserAccountController {

    @Autowired
    private UserAccountService userAccountService;

    /**
     * 用户注册接口
     */
    @Operation(summary = "用户注册")
    @PostMapping("/account/register")
    public CustomResponse register(@RequestBody RegisterRequest request){
        try {
            return userAccountService.register(request.getUsername(), request.getPassword(), 
                    request.getConfirmedPassWord(), request.getEmail());
        } catch (Exception e) {
            e.printStackTrace();
            CustomResponse customResponse = new CustomResponse();
            customResponse.setCode(500);
            customResponse.setMessage("注册出现错误！");
            return customResponse;
        }
    }

    /**
    * 用户登录接口
     */
    @Operation(summary = "用户登录")
    @PostMapping("/account/login")
    public CustomResponse login(@RequestBody LoginRequest request){
        return userAccountService.login(request.getUsername(), request.getPassword());
    }

    /**
     * 管理员登录接口
     */
    @Operation(summary = "管理员登录")
    @PostMapping("/admin/account/login")
    public CustomResponse adminLogin(@RequestBody AdminLoginRequest request) {
        return userAccountService.adminLogin(request.getUsername(), request.getPassword());
    }

    /**
     * 获取当前登录用户信息接口
     */
    @Operation(summary = "获取当前登录用户信息")
    @GetMapping("/personal/info")
    public CustomResponse personalInfo() {
        return userAccountService.personalInfo();
    }

    /**
     * 获取当前登录管理员信息接口
     */
    @Operation(summary = "获取当前登录管理员信息")
    @GetMapping("/admin/personal/info")
    public CustomResponse adminPersonalInfo() {
        return userAccountService.adminPersonalInfo();
    }

    /**
     * 用户退出登录接口
     */
    @Operation(summary = "用户退出登录")
    @GetMapping("/user/account/logout")
    public void logout() {
        userAccountService.logout();
    }

    /**
     * 管理员退出登录接口
     */
    @Operation(summary = "管理员退出登录")
    @GetMapping("/admin/account/logout")
    public void adminLogout() {
        userAccountService.adminLogout();
    }

    /**
     * 修改当前用户密码
     */
    @Operation(summary = "修改用户密码")
    @PostMapping("/user/password/update")
    public CustomResponse updatePassword(@RequestParam("pw") String pw, @RequestParam("npw") String npw) {
        return userAccountService.updatePassword(pw, npw);
    }
}
