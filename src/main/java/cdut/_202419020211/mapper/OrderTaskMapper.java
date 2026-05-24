package cdut._202419020211.mapper;

import cdut._202419020211.entity.OrderTask;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface OrderTaskMapper extends BaseMapper<OrderTask> {

    @Select("SELECT * FROM t_order_task WHERE family_id = #{familyId} ORDER BY create_time DESC")
    List<OrderTask> selectByFamilyId(@Param("familyId") Long familyId);

    @Update("UPDATE t_order_task SET status = #{status} WHERE order_id = #{orderId}")
    int updateStatus(@Param("orderId") Long orderId, @Param("status") Integer status);
}