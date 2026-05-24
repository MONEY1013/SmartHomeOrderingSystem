package cdut._202419020211.controller;

import cdut._202419020211.OV.FamilyListOV;
import cdut._202419020211.common.Result;
import cdut._202419020211.entity.Family;
import cdut._202419020211.entity.FamilyApply;
import cdut._202419020211.entity.FamilyMember;
import cdut._202419020211.service.FamilyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/family")
@RequiredArgsConstructor
@Tag(name = "家庭管理")
public class FamilyController {

    private final FamilyService familyService;

    @Operation(summary = "创建家庭")
    @PostMapping("/create")
    public Result<Family> createFamily(@RequestAttribute(value = "currentUserId", required = false) Long currentUserId,
                                       @RequestBody Map<String, Object> params) {
        String familyName = (String) params.get("familyName");
        String intro = (String) params.get("intro");
        return Result.success(familyService.createFamily(currentUserId, familyName, intro));
    }

    @Operation(summary = "申请加入家庭")
    @PostMapping("/join/apply")
    public Result<Void> applyJoin(@RequestAttribute(value = "currentUserId", required = false) Long currentUserId,
                                  @RequestBody Map<String, Object> params) {
        String familyCode = (String) params.get("familyCode");
        familyService.applyJoin(currentUserId, familyCode);
        return Result.success();
    }

    @Operation(summary = "获取加入申请列表")
    @GetMapping("/join/applyList")
    public Result<List<FamilyApply>> getApplyList(@RequestParam Long familyId) {
        return Result.success(familyService.getApplyList(familyId));
    }

    @Operation(summary = "审核加入申请")
    @PostMapping("/join/review")
    public Result<Void> reviewApply(@RequestBody Map<String, Object> params) {
        Long applyId = ((Number) params.get("applyId")).longValue();
        Integer status = ((Number) params.get("status")).intValue();
        familyService.reviewApply(applyId, status);
        return Result.success();
    }

    @Operation(summary = "获取我的家庭列表")
    @GetMapping("/my/list")
    public Result<List<FamilyListOV>> getMyFamilies(@RequestAttribute(value = "currentUserId", required = false) Long currentUserId) {
        return Result.success(familyService.getMyFamilies(currentUserId));
    }

    @Operation(summary = "获取家庭成员列表")
    @GetMapping("/member/list")
    public Result<List<FamilyMember>> getMembers(@RequestParam Long familyId) {
        return Result.success(familyService.getMembers(familyId));
    }

    @Operation(summary = "踢出家庭成员")
    @PostMapping("/member/kick")
    public Result<Void> kickMember(@RequestAttribute(value = "currentUserId", required = false) Long currentUserId,
                                    @RequestBody Map<String, Object> params) {
        Long familyId = ((Number) params.get("familyId")).longValue();
        Long userId = ((Number) params.get("userId")).longValue();
        familyService.kickMember(currentUserId, familyId, userId);
        return Result.success();
    }

    @Operation(summary = "退出家庭")
    @PostMapping("/quit")
    public Result<Void> quitFamily(@RequestAttribute(value = "currentUserId", required = false) Long currentUserId,
                                   @RequestBody Map<String, Object> params) {
        Long familyId = ((Number) params.get("familyId")).longValue();
        familyService.quitFamily(currentUserId, familyId);
        return Result.success();
    }

    // TODO: 切换当前家庭（前端家庭列表页需要此接口）
    @Operation(summary = "切换当前家庭")
    @PostMapping("/switch")
    public Result<Void> switchFamily(@RequestAttribute(value = "currentUserId", required = false) Long currentUserId,
                                     @RequestBody Map<String, Object> params) {
        Long familyId = ((Number) params.get("familyId")).longValue();
        familyService.switchFamily(currentUserId, familyId);
        return Result.success();
    }

    @Operation(summary = "上传家庭头像")
    @PostMapping("/uploadAvatar")
    public Result<Map<String, String>> uploadFamilyAvatar(@RequestParam("file") MultipartFile file) {
        // TODO: 实现家庭头像上传接口逻辑
        try {
            String url = familyService.uploadFamilyAvatar(file);
            return Result.success(Map.of("url", url));
        } catch (Exception e) {
            return Result.error("头像上传失败: " + e.getMessage());
        }
    }

    @Operation(summary = "更新家庭头像")
    @PostMapping("/avatar/update")
    public Result<Void> updateFamilyAvatar(@RequestAttribute(value = "currentUserId", required = false) Long currentUserId,
                                            @RequestBody Map<String, Object> params) {
        // TODO: 实现更新家庭头像接口逻辑
        Long familyId = ((Number) params.get("familyId")).longValue();
        String avatarUrl = (String) params.get("avatarUrl");
        familyService.updateFamilyAvatar(currentUserId, familyId, avatarUrl);
        return Result.success("家庭头像更新成功");
    }
}
