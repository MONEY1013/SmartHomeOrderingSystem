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
@TableName("t_user")
public class User {
    @TableId(value = "user_id", type = IdType.AUTO)
    private Long userId;
    private String openId = "";
    private String nickName;
    private String avatarUrl ;
    private Integer gender;
    private String birthday;
    private String phone;
    private String allergyList;
    private String tabooList;
    private String preference;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}