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
@TableName("t_social_post")
public class SocialPost {
    @TableId(value = "post_id", type = IdType.AUTO)
    private Long postId;
    private Long userId;
    private String title;
    private String content;
    private String imgList;
    private Long recipeId;
    private Integer likeCount;
    private Integer commentCount;
    private Integer isPublic;
    private LocalDateTime createTime;
}