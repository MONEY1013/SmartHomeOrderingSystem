package cdut._202419020211.service;

import cdut._202419020211.common.PageResult;
import cdut._202419020211.entity.SocialComment;
import cdut._202419020211.entity.SocialPost;
import com.baomidou.mybatisplus.extension.service.IService;

public interface SocialService extends IService<SocialPost> {

    Long publishPost(Long currentUserId, String title, String content, String imgList, Long recipeId, Integer isPublic);

    PageResult<SocialPost> getPostList(int pageNum, int pageSize, String type);

    SocialPost getPostDetail(Long postId);

    Boolean toggleLike(Long currentUserId, Long postId);

    void addComment(Long currentUserId, Long postId, String content, Long parentId);

    PageResult<SocialComment> getCommentList(Long postId, int pageNum, int pageSize);

    Boolean toggleFollow(Long currentUserId, Long targetUserId);

    PageResult<SocialPost> getFollowPostList(Long currentUserId, int pageNum, int pageSize);
}