package cdut._202419020211.mapper;

import cdut._202419020211.entity.Dish;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface DishMapper extends BaseMapper<Dish> {

    @Select("SELECT * FROM t_dish WHERE category_id = #{categoryId} AND family_id IS NULL ORDER BY dish_id")
    List<Dish> selectByCategoryId(@Param("categoryId") Long categoryId);

    @Select("SELECT * FROM t_dish WHERE family_id = #{familyId} ORDER BY dish_id")
    List<Dish> selectByFamilyId(@Param("familyId") Long familyId);

    @Select("SELECT * FROM t_dish WHERE family_id = #{familyId} AND category_id = #{categoryId} ORDER BY dish_id")
    List<Dish> selectByFamilyIdAndCategoryId(@Param("familyId") Long familyId, @Param("categoryId") Long categoryId);

    @Select("SELECT * FROM t_dish WHERE dish_id = #{dishId} AND (family_id = #{familyId} OR family_id IS NULL)")
    Dish selectByDishIdAndFamilyId(@Param("dishId") Long dishId, @Param("familyId") Long familyId);
}