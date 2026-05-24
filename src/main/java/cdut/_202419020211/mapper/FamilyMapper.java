package cdut._202419020211.mapper;

import cdut._202419020211.OV.FamilyListOV;
import cdut._202419020211.entity.Family;
import cdut._202419020211.entity.FamilyApply;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface FamilyMapper extends BaseMapper<Family> {
    @Select(
            "select tf.*,tfm.role from t_family tf " +
                    "left join t_family_member tfm " +
                    "on tf.family_id = tfm.family_id " +
                    "where tfm.user_id = #{currentUserId}"
    )
    List<FamilyListOV> selectFamilyByUserId(Long currentUserId);

    @Select("SELECT * FROM t_family WHERE family_code = #{familyCode}")
    Family selectByCode(@Param("familyCode") String familyCode);

    @Select("SELECT * FROM t_family WHERE creator_id = #{creatorId}")
    Family selectByCreatorId(@Param("creatorId") Long creatorId);

    @Select("SELECT f.* FROM t_family f INNER JOIN t_family_member fm ON f.family_id = fm.family_id WHERE fm.user_id = #{userId}")
    List<Family> selectByUserId(@Param("userId") Long userId);

    @Select("SELECT * FROM t_family_apply WHERE family_id = #{familyId} AND status = 0")
    List<FamilyApply> selectApplyListByFamilyId(Long familyId);
}