package cdut._202419020211.controller;

import cdut._202419020211.common.PageResult;
import cdut._202419020211.common.Result;
import cdut._202419020211.entity.SocialComment;
import cdut._202419020211.entity.SocialPost;
import cdut._202419020211.service.SocialService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/social")
@RequiredArgsConstructor
@Tag(name = "社交管理")
public class SocialController {

    private final SocialService socialService;

    @Operation(summary = "发布帖子")
    @PostMapping("/post/publish")
    public Result<Long> publishPost(@RequestAttribute(value = "currentUserId", required = false) Long currentUserId,
                                    @RequestBody Map<String, Object> params) {
        String title = (String) params.get("title");
        String content = (String) params.get("content");
        String imgList = (String) params.get("imgList");
        Long recipeId = params.get("recipeId") != null ? ((Number) params.get("recipeId")).longValue() : null;
        Integer isPublic = params.get("isPublic") != null ? ((Number) params.get("isPublic")).intValue() : null;
        return Result.success(socialService.publishPost(currentUserId, title, content, imgList, recipeId, isPublic));
    }

    @Operation(summary = "获取帖子列表")
    @GetMapping("/post/list")
    public Result<PageResult<SocialPost>> getPostList(@RequestParam(defaultValue = "1") int pageNum,
                                                      @RequestParam(defaultValue = "10") int pageSize,
                                                      @RequestParam(required = false) String type) {
        return Result.success(socialService.getPostList(pageNum, pageSize, type));
    }

    @Operation(summary = "获取帖子详情")
    @GetMapping("/post/detail")
    public Result<SocialPost> getPostDetail(@RequestParam Long postId) {
        return Result.success(socialService.getPostDetail(postId));
    }

    @Operation(summary = "点赞帖子")
    @PostMapping("/post/like")
    public Result<Boolean> toggleLike(@RequestAttribute(value = "currentUserId", required = false) Long currentUserId,
                                      @RequestBody Map<String, Object> params) {
        Long postId = ((Number) params.get("postId")).longValue();
        return Result.success(socialService.toggleLike(currentUserId, postId));
    }

    @Operation(summary = "添加评论")
    @PostMapping("/comment/add")
    public Result<Void> addComment(@RequestAttribute(value = "currentUserId", required = false) Long currentUserId,
                                   @RequestBody Map<String, Object> params) {
        Long postId = ((Number) params.get("postId")).longValue();
        String content = (String) params.get("content");
        Long parentId = params.get("parentId") != null ? ((Number) params.get("parentId")).longValue() : null;
        socialService.addComment(currentUserId, postId, content, parentId);
        return Result.success();
    }

    @Operation(summary = "获取评论列表")
    @GetMapping("/comment/list")
    public Result<PageResult<SocialComment>> getCommentList(@RequestParam Long postId,
                                                            @RequestParam(defaultValue = "1") int pageNum,
                                                            @RequestParam(defaultValue = "10") int pageSize) {
        return Result.success(socialService.getCommentList(postId, pageNum, pageSize));
    }

    @Operation(summary = "关注用户")
    @PostMapping("/user/follow")
    public Result<Boolean> toggleFollow(@RequestAttribute(value = "currentUserId", required = false) Long currentUserId,
                                        @RequestBody Map<String, Object> params) {
        Long targetUserId = ((Number) params.get("targetUserId")).longValue();
        return Result.success(socialService.toggleFollow(currentUserId, targetUserId));
    }

    @Operation(summary = "获取关注列表的帖子")
    @GetMapping("/post/followList")
    public Result<PageResult<SocialPost>> getFollowPostList(@RequestAttribute(value = "currentUserId", required = false) Long currentUserId,
                                                            @RequestParam(defaultValue = "1") int pageNum,
                                                            @RequestParam(defaultValue = "10") int pageSize) {
        return Result.success(socialService.getFollowPostList(currentUserId, pageNum, pageSize));
    }
}
