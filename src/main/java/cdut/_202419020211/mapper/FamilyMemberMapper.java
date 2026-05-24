package cdut._202419020211.mapper;

import cdut._202419020211.entity.FamilyMember;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface FamilyMemberMapper extends BaseMapper<FamilyMember> {

    @Select("SELECT * FROM t_family_member WHERE family_id = #{familyId}")
    List<FamilyMember> selectByFamilyId(@Param("familyId") Long familyId);

    @Select("SELECT * FROM t_family_member WHERE family_id = #{familyId} AND user_id = #{userId}")
    FamilyMember selectByFamilyIdAndUserId(@Param("familyId") Long familyId, @Param("userId") Long userId);

    @Delete("DELETE FROM t_family_member WHERE family_id = #{familyId} AND user_id = #{userId}")
    int deleteByFamilyIdAndUserId(@Param("familyId") Long familyId, @Param("userId") Long userId);

    @Select("SELECT COUNT(*) FROM t_family_member WHERE user_id = #{userId}")
    int countByUserId(@Param("userId") Long userId);

    @Select("SELECT * FROM t_family_member WHERE family_id = #{familyId} ORDER BY join_time DESC")
    List<FamilyMember> selectMemberListByFamilyId(Long familyId);
}