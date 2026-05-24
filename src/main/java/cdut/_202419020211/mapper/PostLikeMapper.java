package cdut._202419020211.mapper;

import cdut._202419020211.entity.PostLike;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.*;

@Mapper
public interface PostLikeMapper extends BaseMapper<PostLike> {

    @Delete("DELETE FROM t_post_like WHERE post_id = #{postId} AND user_id = #{userId}")
    int deleteByPostIdAndUserId(@Param("postId") Long postId, @Param("userId") Long userId);

    @Select("SELECT * FROM t_post_like WHERE post_id = #{postId} AND user_id = #{userId}")
    PostLike selectByPostIdAndUserId(@Param("postId") Long postId, @Param("userId") Long userId);
}