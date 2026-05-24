package cdut._202419020211.service.impl;

import cdut._202419020211.DTO.DishDTO;
import cdut._202419020211.common.exception.BusinessException;
import cdut._202419020211.entity.Dish;
import cdut._202419020211.entity.DishCategory;
import cdut._202419020211.entity.FamilyMember;
import cdut._202419020211.mapper.DishCategoryMapper;
import cdut._202419020211.mapper.DishMapper;
import cdut._202419020211.mapper.FamilyMemberMapper;
import cdut._202419020211.service.DishService;
import cdut._202419020211.util.AliyunOSSOperator;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DishServiceImpl extends ServiceImpl<DishMapper, Dish> implements DishService {

    private final DishCategoryMapper dishCategoryMapper;
    private final FamilyMemberMapper familyMemberMapper;

    @Resource
    private DishMapper dishMapper;

    @Resource
    private AliyunOSSOperator aliyunOSSOperator;

    public DishServiceImpl(DishCategoryMapper dishCategoryMapper, FamilyMemberMapper familyMemberMapper) {
        this.dishCategoryMapper = dishCategoryMapper;
        this.familyMemberMapper = familyMemberMapper;
    }

    @Override
    public List<DishCategory> getAllCategories() {
        // TODO: 实现获取所有菜品分类业务逻辑
        return dishCategoryMapper.selectAllCategories();
    }

    @Override
    public List<Dish> getDishesByCategory(Long categoryId) {
        // TODO: 实现根据分类获取公共菜品列表业务逻辑
        return dishMapper.selectByCategoryId(categoryId);
    }

    @Override
    public Dish getDishDetail(Long dishId) {
        // TODO: 实现获取菜品详情业务逻辑
        return baseMapper.selectById(dishId);
    }

    @Override
    public List<Dish> getFamilyDishes(Long familyId) {
        // TODO: 实现获取家庭菜品库全部菜品业务逻辑
        return dishMapper.selectByFamilyId(familyId);
    }

    @Override
    public List<Dish> getFamilyDishesByCategory(Long familyId, Long categoryId) {
        // TODO: 实现根据分类获取家庭菜品列表业务逻辑
        return dishMapper.selectByFamilyIdAndCategoryId(familyId, categoryId);
    }

    @Override
    public Dish addDish(Long currentUserId, DishDTO dishDTO) {
        // TODO: 实现添加家庭菜品业务逻辑
        Long familyId = dishDTO.getFamilyId();
        if (familyId == null) {
            throw new BusinessException(400, "家庭ID不能为空");
        }
        // 验证当前用户是否是该家庭的管理员
        FamilyMember member = familyMemberMapper.selectByFamilyIdAndUserId(familyId, currentUserId);
        if (member == null || !"admin".equals(member.getRole())) {
            throw new BusinessException(403, "仅家庭管理员可以添加菜品");
        }
        Dish dish = new Dish();
        dish.setFamilyId(familyId);
        dish.setCategoryId(dishDTO.getCategoryId());
        dish.setDishName(dishDTO.getDishName());
        dish.setDishImg(dishDTO.getDishImg());
        dish.setCookTime(dishDTO.getCookTime());
        dish.setDifficulty(dishDTO.getDifficulty());
        dish.setBaseMaterial(dishDTO.getBaseMaterial());
        dish.setSuitableGroup(dishDTO.getSuitableGroup());
        dish.setCreateTime(LocalDateTime.now());
        dish.setUpdateTime(LocalDateTime.now());
        save(dish);
        return dish;
    }

    @Override
    public Dish updateDish(Long currentUserId, DishDTO dishDTO) {
        // TODO: 实现更新家庭菜品业务逻辑
        Long dishId = dishDTO.getDishId();
        Long familyId = dishDTO.getFamilyId();
        if (dishId == null || familyId == null) {
            throw new BusinessException(400, "菜品ID和家庭ID不能为空");
        }
        // 验证菜品是否存在且属于该家庭
        Dish existingDish = dishMapper.selectByDishIdAndFamilyId(dishId, familyId);
        if (existingDish == null) {
            throw new BusinessException(404, "菜品不存在");
        }
        if (existingDish.getFamilyId() == null) {
            throw new BusinessException(403, "无法修改公共菜品");
        }
        // 验证当前用户是否是该家庭的管理员
        FamilyMember member = familyMemberMapper.selectByFamilyIdAndUserId(familyId, currentUserId);
        if (member == null || !"admin".equals(member.getRole())) {
            throw new BusinessException(403, "仅家庭管理员可以修改菜品");
        }
        existingDish.setCategoryId(dishDTO.getCategoryId());
        existingDish.setDishName(dishDTO.getDishName());
        existingDish.setDishImg(dishDTO.getDishImg());
        existingDish.setCookTime(dishDTO.getCookTime());
        existingDish.setDifficulty(dishDTO.getDifficulty());
        existingDish.setBaseMaterial(dishDTO.getBaseMaterial());
        existingDish.setSuitableGroup(dishDTO.getSuitableGroup());
        existingDish.setUpdateTime(LocalDateTime.now());
        updateById(existingDish);
        return existingDish;
    }

    @Override
    public void deleteDish(Long currentUserId, Long dishId, Long familyId) {
        // TODO: 实现删除家庭菜品业务逻辑
        if (dishId == null || familyId == null) {
            throw new BusinessException(400, "菜品ID和家庭ID不能为空");
        }
        // 验证菜品是否存在且属于该家庭
        Dish existingDish = dishMapper.selectByDishIdAndFamilyId(dishId, familyId);
        if (existingDish == null) {
            throw new BusinessException(404, "菜品不存在");
        }
        if (existingDish.getFamilyId() == null) {
            throw new BusinessException(403, "无法删除公共菜品");
        }
        // 验证当前用户是否是该家庭的管理员
        FamilyMember member = familyMemberMapper.selectByFamilyIdAndUserId(familyId, currentUserId);
        if (member == null || !"admin".equals(member.getRole())) {
            throw new BusinessException(403, "仅家庭管理员可以删除菜品");
        }
        removeById(dishId);
    }

    @Override
    public String uploadDishImage(MultipartFile file) throws Exception {
        // TODO: 实现菜品图片上传至阿里云OSS业务逻辑
        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null || originalFilename.isEmpty()) {
            throw new BusinessException(400, "文件名不能为空");
        }
        return aliyunOSSOperator.upload(file.getBytes(), originalFilename);
    }
}