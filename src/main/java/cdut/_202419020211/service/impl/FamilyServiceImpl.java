package cdut._202419020211.service.impl;

import cdut._202419020211.OV.FamilyListOV;
import cdut._202419020211.common.Result;
import cdut._202419020211.common.exception.BusinessException;
import cdut._202419020211.entity.Family;
import cdut._202419020211.entity.FamilyApply;
import cdut._202419020211.entity.FamilyMember;
import cdut._202419020211.mapper.FamilyApplyMapper;
import cdut._202419020211.mapper.FamilyMapper;
import cdut._202419020211.mapper.FamilyMemberMapper;
import cdut._202419020211.service.FamilyService;
import cdut._202419020211.util.AliyunOSSOperator;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static cdut._202419020211.util.GenerateFamilyCodeUtil.generateFamilyCode;

@Service
public class FamilyServiceImpl extends ServiceImpl<FamilyMapper, Family> implements FamilyService {
    @Resource
    private FamilyMapper familyMapper;
    @Autowired
    private FamilyMemberMapper familyMemberMapper;
    @Autowired
    private FamilyApplyMapper familyApplyMapper;

    @Resource
    private AliyunOSSOperator aliyunOSSOperator;

    @Override
    public Family createFamily(Long currentUserId, String familyName, String intro) {
        // 实现创建家庭逻辑
        // 1. 创建Family记录
        Family family = new Family();
        family.setFamilyName(familyName);
        family.setIntro(intro);
        family.setFamilyCode(generateFamilyCode());
        family.setCreatorId(currentUserId);
        family.setCreateTime(LocalDateTime.now());
        save(family);
        // 2. 将当前用户设为家庭管理员（FamilyMember role=admin）
        FamilyMember familyMember = new FamilyMember();
        familyMember.setFamilyId(family.getFamilyId());
        familyMember.setUserId(currentUserId);
        familyMember.setRole("admin");
        familyMember.setJoinTime(LocalDateTime.now());
        familyMemberMapper.insert(familyMember);
        return family;
    }

    @Override
    public Result<Object> applyJoin(Long currentUserId, String familyCode) {
        // 实现申请加入家庭逻辑
        // 1. 根据familyCode查找家庭
        Family family = familyMapper.selectByCode(familyCode);
        if (family == null) {
            return Result.error("该家庭不存在");
        }
        // 2. 检查用户是否已申请过该家庭
        FamilyApply familyApply = familyApplyMapper.selectByFamilyIdAndUserId(family.getFamilyId(), currentUserId);
        if (familyApply != null) {
            return Result.error("已申请过该家庭");
        }
        // 3. 检查用户是否已加入该家庭
        familyApply = familyApplyMapper.selectByFamilyIdAndUserId(family.getFamilyId(), currentUserId);
        if (familyApply != null && familyApply.getStatus() == 1) {
            return Result.error("已加入该家庭");
        }
        // 4. 添加FamilyApply记录（status=待审核）
        FamilyApply familyApply1 = new FamilyApply();
        familyApply1.setFamilyId(family.getFamilyId());
        familyApply1.setUserId(currentUserId);
        familyApply1.setApplyTime(LocalDateTime.now());
        familyApply1.setStatus(0);
        familyApplyMapper.insert(familyApply1);
        return Result.success("申请已提交，等待管理员审核");
    }

    @Override
    public List<FamilyApply> getApplyList(Long familyId) {
        // TODO: 实现获取加入申请列表逻辑
        // 查询该家庭所有待审核的申请，关联查询申请人昵称和头像
        List<FamilyApply> familyApplies = familyMapper.selectApplyListByFamilyId(familyId);
        return familyApplies;
    }

    @Override
    public void reviewApply(Long applyId, Integer status) {
        // 实现审核加入申请逻辑
        // 1. 更新申请状态（通过/拒绝）
        familyApplyMapper.updateStatus(applyId, status);
        FamilyApply familyApply = familyApplyMapper.selectById(applyId);
        // 2. 如果通过，将申请人添加为家庭成员（FamilyMember）
        if (status == 1) {
            FamilyMember familyMember = new FamilyMember();
            familyMember.setFamilyId(familyApply.getFamilyId());
            familyMember.setUserId(familyApply.getUserId());
            familyMember.setRole("user");
            familyMember.setJoinTime(LocalDateTime.now());
            familyMemberMapper.insert(familyMember);
        }
    }

    @Override
    public List<FamilyListOV> getMyFamilies(Long currentUserId) {
        // 实现获取我的家庭列表逻辑
        // 根据userId查询FamilyMember表，获取所有家庭信息
        List<FamilyListOV> families = familyMapper.selectFamilyByUserId(currentUserId);
        log.debug(families.toString());
        return families;
    }

    @Override
    public List<FamilyMember> getMembers(Long familyId) {
        // 实现获取家庭成员列表逻辑
        // 根据familyId查询FamilyMember表，关联查询用户昵称和头像
        return familyMemberMapper.selectMemberListByFamilyId(familyId);
    }

    @Override
    public Result<Object> kickMember(Long currentUserId, Long familyId, Long userId) {
        // TODO: 实现踢出家庭成员逻辑
        // 1. 验证操作者是否是管理员
        FamilyMember familyMember = familyMemberMapper.selectByFamilyIdAndUserId(familyId, currentUserId);
        if (familyMember == null || !familyMember.getRole().equals("管理员")) {
            return Result.error("您不是该家庭的管理员");
        }
        // 2. 不能踢出自己
        if (userId.equals(currentUserId)) {
            return Result.error("不能踢出自己");
        }
        // 3. 删除FamilyMember记录
        familyMemberMapper.deleteByFamilyIdAndUserId(familyId, userId);
        return Result.success("踢出成功");
    }

    @Override
    public Result<Object> quitFamily(Long currentUserId, Long familyId) {
        // 实现退出家庭逻辑
        // 1. 验证用户是否是该家庭的成员
        FamilyMember familyMember = familyMemberMapper.selectByFamilyIdAndUserId(familyId, currentUserId);
        if (familyMember == null) {
            return Result.error("您不是该家庭的成员");
        }
        // 2. 删除FamilyMember记录
        familyMemberMapper.deleteByFamilyIdAndUserId(familyId, currentUserId);
        return Result.success("退出成功");
    }

    @Override
    public void switchFamily(Long currentUserId, Long familyId) {
        // TODO: 实现切换当前家庭逻辑
        // 1. 验证用户是否是该家庭的成员
        // 2. 更新用户的当前家庭标识
    }

    @Override
    public String uploadFamilyAvatar(MultipartFile file) throws Exception {
        // TODO: 实现家庭头像上传至阿里云OSS业务逻辑
        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null || originalFilename.isEmpty()) {
            throw new BusinessException(400, "文件名不能为空");
        }
        return aliyunOSSOperator.upload(file.getBytes(), originalFilename);
    }

    @Override
    public void updateFamilyAvatar(Long currentUserId, Long familyId, String avatarUrl) {
        // TODO: 实现更新家庭头像业务逻辑
        Family family = familyMapper.selectById(familyId);
        if (family == null) {
            throw new BusinessException(404, "家庭不存在");
        }
        // 验证当前用户是否是该家庭的管理员
        FamilyMember member = familyMemberMapper.selectByFamilyIdAndUserId(familyId, currentUserId);
        if (member == null || !"admin".equals(member.getRole())) {
            throw new BusinessException(403, "仅家庭管理员可以修改家庭头像");
        }
        family.setAvatarUrl(avatarUrl);
        familyMapper.updateById(family);
    }
}