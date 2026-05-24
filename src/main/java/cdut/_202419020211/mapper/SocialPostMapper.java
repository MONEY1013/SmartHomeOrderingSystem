package cdut._202419020211.mapper;

import cdut._202419020211.entity.SocialPost;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface SocialPostMapper extends BaseMapper<SocialPost> {

    @Select("SELECT * FROM t_social_post ORDER BY create_time DESC")
    List<SocialPost> selectAllPosts();

    @Update("UPDATE t_social_post SET like_count = like_count + 1 WHERE post_id = #{postId}")
    int incrementLikeCount(@Param("postId") Long postId);

    @Update("UPDATE t_social_post SET like_count = like_count - 1 WHERE post_id = #{postId}")
    int decrementLikeCount(@Param("postId") Long postId);

    @Update("UPDATE t_social_post SET comment_count = comment_count + 1 WHERE post_id = #{postId}")
    int incrementCommentCount(@Param("postId") Long postId);

    @Select("SELECT * FROM t_social_post WHERE user_id = #{userId} ORDER BY create_time DESC")
    List<SocialPost> selectByUserId(@Param("userId") Long userId);
}