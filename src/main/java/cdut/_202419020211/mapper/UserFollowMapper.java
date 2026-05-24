package cdut._202419020211.mapper;

import cdut._202419020211.entity.UserFollow;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserFollowMapper extends BaseMapper<UserFollow> {

    @Delete("DELETE FROM t_user_follow WHERE user_id = #{userId} AND target_user_id = #{targetUserId}")
    int deleteByUserIdAndTarget(@Param("userId") Long userId, @Param("targetUserId") Long targetUserId);

    @Select("SELECT * FROM t_user_follow WHERE user_id = #{userId} AND target_user_id = #{targetUserId}")
    UserFollow selectByUserIdAndTarget(@Param("userId") Long userId, @Param("targetUserId") Long targetUserId);

    @Select("SELECT * FROM t_user_follow WHERE user_id = #{userId}")
    List<UserFollow> selectByUserId(@Param("userId") Long userId);
}