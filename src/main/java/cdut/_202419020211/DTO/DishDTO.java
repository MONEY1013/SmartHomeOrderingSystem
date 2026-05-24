package cdut._202419020211.DTO;

import lombok.Data;

@Data
public class DishDTO {
    private Long dishId;
    private Long familyId;
    private Long categoryId;
    private String dishName;
    private String dishImg;
    private String cookTime;
    private String difficulty;
    private String baseMaterial;
    private String suitableGroup;
}
