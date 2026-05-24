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
@TableName("t_order_task")
public class OrderTask {
    @TableId(value = "order_id", type = IdType.AUTO)
    private Long orderId;
    private Long familyId;
    private String title;
    private String remark;
    private Integer status;
    private Long creatorId;
    private LocalDateTime createTime;
}