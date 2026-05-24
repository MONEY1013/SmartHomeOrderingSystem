package cdut._202419020211.controller;

import cdut._202419020211.DTO.SmsCodeDTO;
import cdut._202419020211.DTO.UserLoginDTO;
import cdut._202419020211.DTO.UserRegisterDTO;
import cdut._202419020211.DTO.WxLoginDTO;
import cdut._202419020211.common.Result;
import cdut._202419020211.entity.User;
import cdut._202419020211.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
@Tag(name = "用户管理")
public class UserController{

    private final UserService userService;

    @Operation(summary = "微信小程序登录")
    @PostMapping("/login/wxMini")
    public Result<Map<String, Object>> wxMiniLogin(@RequestBody WxLoginDTO wxLoginDTO) {
        return Result.success(userService.loginByWxMini(wxLoginDTO.getCode()));
    }

    @Operation(summary = "发送短信验证码")
    @PostMapping("/send/smsCode")
    public Result<Void> sendSmsCode(@RequestBody SmsCodeDTO smsCodeDTO) {
        userService.sendSmsCode(smsCodeDTO.getPhone());
        return Result.success();
    }

    @Operation(summary = "手机号验证码登录")
    @PostMapping("/login/phone")
    public Result<Map<String, Object>> phoneLogin(@RequestBody UserLoginDTO userLoginDTO) {
        return Result.success(userService.loginByPhone(
                userLoginDTO.getPhone(),
                userLoginDTO.getSmsCode()
                ));
    }

    @Operation(summary = "获取用户信息")
    @GetMapping("/info/get")
    public Result<User> getUserInfo(@RequestAttribute(value = "currentUserId", required = false) Long currentUserId) {
        return Result.success(userService.getUserInfo(currentUserId));
    }

    @Operation(summary = "更新用户信息")
    @PostMapping("/info/update")
    public Result<Void> updateUserInfo(@RequestAttribute(value = "currentUserId", required = false) Long currentUserId,
                                       @RequestBody Map<String, Object> params) {
        String nickName = (String) params.get("nickName");
        String avatarUrl = (String) params.get("avatarUrl");
        Integer gender = params.get("gender") != null ? ((Number) params.get("gender")).intValue() : null;
        String birthday = (String) params.get("birthday");
        userService.updateUserInfo(currentUserId, nickName, avatarUrl, gender, birthday);
        return Result.success();
    }

    @Operation(summary = "更新过敏信息")
    @PostMapping("/info/updateAllergy")
    public Result<Void> updateAllergy(@RequestAttribute(value = "currentUserId", required = false) Long currentUserId,
                                      @RequestBody Map<String, Object> params) {
        String allergyList = params.get("allergyList") != null ? params.get("allergyList").toString() : null;
        String tabooList = params.get("tabooList") != null ? params.get("tabooList").toString() : null;
        String preference = (String) params.get("preference");
        userService.updateAllergy(currentUserId, allergyList, tabooList, preference);
        return Result.success();
    }

    @Operation(summary = "用户登出")
    @PostMapping("/logout")
    public Result<Void> logout(@RequestAttribute(value = "currentUserId", required = false) Long currentUserId) {
        userService.logout(currentUserId);
        return Result.success();
    }

    @Operation(summary = "用户注册")
    @PostMapping("/register")
    public Result<Void> register(@RequestBody UserRegisterDTO registerDTO) {
        userService.register(registerDTO.getPhone(), registerDTO.getSmsCode(), registerDTO.getNickName());
        return Result.success();
    }
}
