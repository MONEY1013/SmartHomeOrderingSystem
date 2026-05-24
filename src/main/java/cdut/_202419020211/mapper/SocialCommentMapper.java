package cdut._202419020211.mapper;

import cdut._202419020211.entity.SocialComment;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface SocialCommentMapper extends BaseMapper<SocialComment> {

    @Select("SELECT * FROM t_social_comment WHERE post_id = #{postId} ORDER BY create_time ASC")
    List<SocialComment> selectByPostId(@Param("postId") Long postId);
}