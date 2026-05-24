package cdut._202419020211.mapper;

import cdut._202419020211.entity.MemberConfirm;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface MemberConfirmMapper extends BaseMapper<MemberConfirm> {

    @Select("SELECT * FROM t_member_confirm WHERE order_id = #{orderId}")
    List<MemberConfirm> selectByOrderId(@Param("orderId") Long orderId);

    @Select("SELECT * FROM t_member_confirm WHERE order_id = #{orderId} AND user_id = #{userId}")
    MemberConfirm selectByOrderIdAndUserId(@Param("orderId") Long orderId, @Param("userId") Long userId);
}