package az.developia.restaurantservice.mapper;

import az.developia.restaurantservice.entity.MenuItemEntity;
import az.developia.restaurantservice.request.AddMenuItemRequest;
import az.developia.restaurantservice.request.UpdateMenuItemRequest;
import az.developia.restaurantservice.response.MenuItemResponse;

import java.util.List;
import java.util.stream.Collectors;

public class MenuItemMapper {

    public static MenuItemEntity toEntity(AddMenuItemRequest request) {
        MenuItemEntity entity = new MenuItemEntity();
        entity.setName(request.getName());
        entity.setDescription(request.getDescription());
        entity.setPrice(request.getPrice());
        // category will be set in service
        return entity;
    }

    public static MenuItemEntity toEntity(UpdateMenuItemRequest request) {
        MenuItemEntity entity = new MenuItemEntity();
        entity.setName(request.getName());
        entity.setDescription(request.getDescription());
        entity.setPrice(request.getPrice());
        // category will be set in service
        return entity;
    }

    public static MenuItemResponse toResponse(MenuItemEntity entity) {
        MenuItemResponse response = new MenuItemResponse();
        response.setId(entity.getId());
        response.setName(entity.getName());
        response.setDescription(entity.getDescription());
        response.setPrice(entity.getPrice());
        if (entity.getCategory() != null) {
            response.setCategoryId(entity.getCategory().getId());
            response.setCategoryName(entity.getCategory().getName());
        }
        return response;
    }

    public static List<MenuItemResponse> toResponseList(List<MenuItemEntity> entities) {
        return entities.stream()
                .map(MenuItemMapper::toResponse)
                .collect(Collectors.toList());
    }
}