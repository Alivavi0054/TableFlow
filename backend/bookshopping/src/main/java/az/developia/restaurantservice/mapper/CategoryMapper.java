package az.developia.restaurantservice.mapper;

import az.developia.restaurantservice.entity.CategoryEntity;
import az.developia.restaurantservice.response.CategoryResponse;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    private final ModelMapper modelMapper = new ModelMapper();

    public CategoryResponse toResponse(CategoryEntity category) {
        return modelMapper.map(category, CategoryResponse.class);
    }
}