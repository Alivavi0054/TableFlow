package az.developia.restaurantservice.mapper;

import az.developia.restaurantservice.entity.MenuItemEntity;
import az.developia.restaurantservice.response.MenuItemResponse;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MenuItemMapper {

    private final ModelMapper modelMapper;
    private final CategoryMapper categoryMapper;

    public MenuItemResponse toResponse(MenuItemEntity menuItem) {
        MenuItemResponse response = modelMapper.map(menuItem, MenuItemResponse.class);
        if (menuItem.getCategory() != null) {
            response.setCategory(categoryMapper.toResponse(menuItem.getCategory()));
        }
        return response;
    }
}