package cdut._202419020211.controller;

import cdut._202419020211.DTO.SmsCodeDTO;
import cdut._202419020211.DTO.UserLoginDTO;
import cdut._202419020211.DTO.UserRegisterDTO;
import cdut._202419020211.DTO.WxLoginDTO;
import cdut._202419020211.common.Result;
import cdut._202419020211.entity.User;
import cdut._202419020211.service.UserService;
import cdut._202419020211.util.AliyunOSSOperator;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
@Tag(name = "用户管理")
public class UserController{

    private final UserService userService;
    private final AliyunOSSOperator aliyunOSSOperator;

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

    @Operation(summary = "上传用户头像")
    @PostMapping("/avatar/upload")
    public Result<Map<String, String>> uploadUserAvatar(@RequestParam("file") MultipartFile file) {
        // TODO: 实现用户头像上传至阿里云OSS业务逻辑
        // 1. 验证文件格式（jpg/png/gif/webp）
        // 2. 验证文件大小（最大5MB）
        // 3. 调用AliyunOSSOperator上传文件
        // 4. 返回上传后的URL
        try {
            String originalFilename = file.getOriginalFilename();
            if (originalFilename == null || originalFilename.isEmpty()) {
                return Result.error("文件名不能为空");
            }
            String url = aliyunOSSOperator.upload(file.getBytes(), originalFilename);
            return Result.success(Map.of("url", url));
        } catch (Exception e) {
            return Result.error("头像上传失败: " + e.getMessage());
        }
    }

    @Operation(summary = "更新用户头像URL")
    @PostMapping("/avatar/update")
    public Result<Void> updateUserAvatar(@RequestAttribute(value = "currentUserId", required = false) Long currentUserId,
                                         @RequestBody Map<String, String> params) {
        // TODO: 实现更新用户头像URL业务逻辑
        // 1. 验证用户是否存在
        // 2. 验证URL格式是否合法
        // 3. 更新用户头像URL到数据库
        String avatarUrl = params.get("avatarUrl");
        userService.updateUserInfo(currentUserId, null, avatarUrl, null, null);
        return Result.success("头像更新成功");
    }
}
