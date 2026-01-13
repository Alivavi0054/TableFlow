package az.developia.restaurantservice.service;

import az.developia.restaurantservice.entity.MenuItemEntity;
import az.developia.restaurantservice.exception.CustomException;
import az.developia.restaurantservice.repository.MenuItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MenuItemService {

    private final MenuItemRepository menuItemRepository;

    public List<MenuItemEntity> getAllMenuItems() {
        return menuItemRepository.findAll();
    }

    public MenuItemEntity getMenuItemById(Long id) {
        return menuItemRepository.findById(id)
                .orElseThrow(() -> new CustomException("Menu item not found", "Not Found", 404));
    }

    public List<MenuItemEntity> getMenuItemsByCategory(Long categoryId) {
        return menuItemRepository.findByCategoryId(categoryId);
    }

    public MenuItemEntity createMenuItem(MenuItemEntity menuItem) {
        return menuItemRepository.save(menuItem);
    }

    public MenuItemEntity updateMenuItem(Long id, MenuItemEntity menuItemDetails) {
        MenuItemEntity menuItem = getMenuItemById(id);
        menuItem.setName(menuItemDetails.getName());
        menuItem.setDescription(menuItemDetails.getDescription());
        menuItem.setPrice(menuItemDetails.getPrice());
        menuItem.setImageUrl(menuItemDetails.getImageUrl());
        menuItem.setAvailable(menuItemDetails.getAvailable());
        menuItem.setCategory(menuItemDetails.getCategory());
        return menuItemRepository.save(menuItem);
    }

    public void deleteMenuItem(Long id) {
        MenuItemEntity menuItem = getMenuItemById(id);
        menuItemRepository.delete(menuItem);
    }
}