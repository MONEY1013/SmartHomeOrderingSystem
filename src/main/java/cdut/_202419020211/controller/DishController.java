package cdut._202419020211.controller;

import cdut._202419020211.DTO.DishDTO;
import cdut._202419020211.common.Result;
import cdut._202419020211.entity.Dish;
import cdut._202419020211.entity.DishCategory;
import cdut._202419020211.service.DishService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/dish")
@RequiredArgsConstructor
@Tag(name = "菜品管理")
public class DishController {

    private final DishService dishService;

    @Operation(summary = "获取所有菜品分类")
    @GetMapping("/category/all")
    public Result<List<DishCategory>> getAllCategories() {
        return Result.success(dishService.getAllCategories());
    }

    @Operation(summary = "根据分类获取菜品列表")
    @GetMapping("/list/byCategory")
    public Result<List<Dish>> getDishesByCategory(@RequestParam Long categoryId) {
        return Result.success(dishService.getDishesByCategory(categoryId));
    }

    @Operation(summary = "获取菜品详情")
    @GetMapping("/detail")
    public Result<Dish> getDishDetail(@RequestParam Long dishId) {
        return Result.success(dishService.getDishDetail(dishId));
    }

    @Operation(summary = "获取家庭菜品库列表")
    @GetMapping("/family/list")
    public Result<List<Dish>> getFamilyDishes(@RequestParam Long familyId,
                                               @RequestParam(required = false) Long categoryId) {
        if (categoryId != null) {
            return Result.success(dishService.getFamilyDishesByCategory(familyId, categoryId));
        }
        return Result.success(dishService.getFamilyDishes(familyId));
    }

    @Operation(summary = "添加家庭菜品")
    @PostMapping("/add")
    public Result<Dish> addDish(@RequestAttribute(value = "currentUserId", required = false) Long currentUserId,
                                @RequestBody DishDTO dishDTO) {
        // TODO: 实现添加家庭菜品接口逻辑
        return Result.success("菜品添加成功", dishService.addDish(currentUserId, dishDTO));
    }

    @Operation(summary = "更新家庭菜品")
    @PostMapping("/update")
    public Result<Dish> updateDish(@RequestAttribute(value = "currentUserId", required = false) Long currentUserId,
                                   @RequestBody DishDTO dishDTO) {
        // TODO: 实现更新家庭菜品接口逻辑
        return Result.success("菜品更新成功", dishService.updateDish(currentUserId, dishDTO));
    }

    @Operation(summary = "删除家庭菜品")
    @PostMapping("/delete")
    public Result<Void> deleteDish(@RequestAttribute(value = "currentUserId", required = false) Long currentUserId,
                                   @RequestBody Map<String, Object> params) {
        // TODO: 实现删除家庭菜品接口逻辑
        Long dishId = ((Number) params.get("dishId")).longValue();
        Long familyId = ((Number) params.get("familyId")).longValue();
        dishService.deleteDish(currentUserId, dishId, familyId);
        return Result.success("菜品删除成功");
    }

    @Operation(summary = "上传菜品图片")
    @PostMapping("/uploadImage")
    public Result<Map<String, String>> uploadDishImage(@RequestParam("file") MultipartFile file) {
        // TODO: 实现菜品图片上传接口逻辑
        try {
            String url = dishService.uploadDishImage(file);
            return Result.success(Map.of("url", url));
        } catch (Exception e) {
            return Result.error("图片上传失败: " + e.getMessage());
        }
    }
}
