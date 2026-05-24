package cdut._202419020211.mapper;

import cdut._202419020211.entity.OrderItem;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface OrderItemMapper extends BaseMapper<OrderItem> {

    @Select("SELECT * FROM t_order_item WHERE order_id = #{orderId}")
    List<OrderItem> selectByOrderId(@Param("orderId") Long orderId);

    @Delete("DELETE FROM t_order_item WHERE order_id = #{orderId} AND dish_id = #{dishId}")
    int deleteByOrderIdAndDishId(@Param("orderId") Long orderId, @Param("dishId") Long dishId);

    @Delete("DELETE FROM t_order_item WHERE order_id = #{orderId}")
    int deleteByOrderId(@Param("orderId") Long orderId);
}