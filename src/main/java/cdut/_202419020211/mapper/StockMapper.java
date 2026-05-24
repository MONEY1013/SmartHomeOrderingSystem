package cdut._202419020211.mapper;

import cdut._202419020211.entity.StockItem;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface StockMapper extends BaseMapper<StockItem> {

    @Select("SELECT * FROM t_stock_item WHERE family_id = #{familyId} ORDER BY create_time DESC")
    List<StockItem> selectByFamilyId(@Param("familyId") Long familyId);
}