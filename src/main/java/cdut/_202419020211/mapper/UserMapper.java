package cdut._202419020211.mapper;

import cdut._202419020211.entity.User;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper extends BaseMapper<User> {

    @Select("SELECT * FROM t_user WHERE open_id = #{openId}")
    User selectByOpenId(@Param("openId") String openId);

    @Select("SELECT * FROM t_user WHERE phone = #{phone}")
    User selectByPhone(@Param("phone") String phone);
}