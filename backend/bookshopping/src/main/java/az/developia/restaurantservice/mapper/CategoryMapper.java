package az.developia.restaurantservice.mapper;

import az.developia.restaurantservice.entity.CategoryEntity;
import az.developia.restaurantservice.response.CategoryResponse;

import java.util.List;
import java.util.stream.Collectors;

public class CategoryMapper {
    public static CategoryResponse toDTO(CategoryEntity category) {
        CategoryResponse response = new CategoryResponse();
        response.setId(category.getId());
        response.setName(category.getName());
        return response;
    }

    public static List<CategoryResponse> toDTOList(List<CategoryEntity> categories) {
        return categories.stream()
                .map(CategoryMapper::toDTO)
                .collect(Collectors.toList());
    }
}
