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
@TableName("t_dish")
public class Dish {
    @TableId(value = "dish_id", type = IdType.AUTO)
    private Long dishId;
    private Long familyId;
    private Long categoryId;
    private String dishName;
    private String dishImg;
    private String cookTime;
    private String difficulty;
    private String baseMaterial;
    private String suitableGroup;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}