package cdut._202419020211.mapper;

import cdut._202419020211.entity.FamilyApply;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface FamilyApplyMapper extends BaseMapper<FamilyApply> {

    @Select("SELECT * FROM t_family_apply WHERE family_id = #{familyId} AND status = 0 ORDER BY apply_time DESC")
    List<FamilyApply> selectPendingByFamilyId(@Param("familyId") Long familyId);

    @Update("UPDATE t_family_apply SET status = #{status} WHERE apply_id = #{applyId}")
    int updateStatus(@Param("applyId") Long applyId, @Param("status") Integer status);

    @Select("SELECT * FROM t_family_apply WHERE family_id = #{familyId} AND user_id = #{userId}")
    FamilyApply selectByFamilyIdAndUserId(@Param("familyId") Long familyId, @Param("userId") Long userId);
}