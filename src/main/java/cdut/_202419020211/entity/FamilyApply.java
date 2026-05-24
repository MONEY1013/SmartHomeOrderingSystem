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
@TableName("t_family_apply")
public class FamilyApply {
    @TableId(value = "apply_id", type = IdType.AUTO)
    private Long applyId;
    private Long familyId;
    private Long userId;
    private LocalDateTime applyTime;
    private Integer status;
}