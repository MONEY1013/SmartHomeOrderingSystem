package cdut._202419020211.service;

import cdut._202419020211.OV.FamilyListOV;
import cdut._202419020211.common.Result;
import cdut._202419020211.entity.Family;
import cdut._202419020211.entity.FamilyApply;
import cdut._202419020211.entity.FamilyMember;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface FamilyService extends IService<Family> {

    Family createFamily(Long currentUserId, String familyName, String intro);

    Result<Object> applyJoin(Long currentUserId, String familyCode);

    List<FamilyApply> getApplyList(Long familyId);

    void reviewApply(Long applyId, Integer status);

    List<FamilyListOV> getMyFamilies(Long currentUserId);

    List<FamilyMember> getMembers(Long familyId);

    Result<Object> kickMember(Long currentUserId, Long familyId, Long userId);

    Result<Object> quitFamily(Long currentUserId, Long familyId);

    // TODO: 切换当前家庭（前端需要此接口）
    void switchFamily(Long currentUserId, Long familyId);

    String uploadFamilyAvatar(MultipartFile file) throws Exception;

    void updateFamilyAvatar(Long currentUserId, Long familyId, String avatarUrl);
}