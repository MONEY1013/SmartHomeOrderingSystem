package cdut._202419020211.OV;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FamilyListOV {
    private Long familyId;
    private String familyName;
    private String familyCode;
    private String intro;
    private String avatarUrl;
    private String qrcodeUrl;
    private Long creatorId;
    private LocalDateTime createTime;
    private String role;
}
