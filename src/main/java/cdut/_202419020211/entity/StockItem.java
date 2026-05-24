package cdut._202419020211.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("t_stock_item")
public class StockItem {
    @TableId(value = "stock_id", type = IdType.AUTO)
    private Long stockId;
    private Long familyId;
    private String materialName;
    private Integer num;
    private String unit;
    private LocalDate expireTime;
    private LocalDateTime createTime;
}