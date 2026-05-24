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
@TableName("t_family")
public class Family {
    @TableId(value = "family_id", type = IdType.AUTO)
    private Long familyId;
    private String familyName;
    private String familyCode;
    private String intro;
    private String avatarUrl;
    private String qrcodeUrl;
    private Long creatorId;
    private LocalDateTime createTime;
}