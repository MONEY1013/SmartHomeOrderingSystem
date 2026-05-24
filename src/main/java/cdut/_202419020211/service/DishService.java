package cdut._202419020211.service;

import cdut._202419020211.DTO.DishDTO;
import cdut._202419020211.entity.Dish;
import cdut._202419020211.entity.DishCategory;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface DishService extends IService<Dish> {

    List<DishCategory> getAllCategories();

    List<Dish> getDishesByCategory(Long categoryId);

    Dish getDishDetail(Long dishId);

    List<Dish> getFamilyDishes(Long familyId);

    List<Dish> getFamilyDishesByCategory(Long familyId, Long categoryId);

    Dish addDish(Long currentUserId, DishDTO dishDTO);

    Dish updateDish(Long currentUserId, DishDTO dishDTO);

    void deleteDish(Long currentUserId, Long dishId, Long familyId);

    String uploadDishImage(MultipartFile file) throws Exception;
}