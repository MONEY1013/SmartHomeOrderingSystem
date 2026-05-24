package cdut._202419020211.mapper;

import cdut._202419020211.entity.ChatMessage;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ChatMessageMapper extends BaseMapper<ChatMessage> {

    @Select("SELECT * FROM t_chat_message WHERE family_id = #{familyId} ORDER BY send_time DESC")
    List<ChatMessage> selectByFamilyId(@Param("familyId") Long familyId);
}