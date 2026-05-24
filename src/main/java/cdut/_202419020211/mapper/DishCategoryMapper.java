package cdut._202419020211.mapper;

import cdut._202419020211.entity.DishCategory;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface DishCategoryMapper extends BaseMapper<DishCategory> {

    @Select("SELECT * FROM t_dish_category ORDER BY category_id")
    List<DishCategory> selectAllCategories();
}