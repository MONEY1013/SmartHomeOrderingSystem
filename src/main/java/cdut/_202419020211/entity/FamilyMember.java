package cdut._202419020211.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("t_family_member")
public class FamilyMember {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    private Long familyId;
    private Long userId;
    private String role;
    private LocalDateTime joinTime;
}