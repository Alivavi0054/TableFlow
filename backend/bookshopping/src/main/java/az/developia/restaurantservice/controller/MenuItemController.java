package az.developia.restaurantservice.controller;

import az.developia.restaurantservice.entity.MenuItemEntity;
import az.developia.restaurantservice.mapper.MenuItemMapper;
import az.developia.restaurantservice.request.AddMenuItemRequest;
import az.developia.restaurantservice.response.MenuItemResponse;
import az.developia.restaurantservice.response.MessageResponse;
import az.developia.restaurantservice.service.CategoryService;
import az.developia.restaurantservice.service.MenuItemService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/menu-items")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class MenuItemController {

    private final MenuItemService menuItemService;
    private final CategoryService categoryService;
    private final MenuItemMapper menuItemMapper;

    @GetMapping
    @Operation(summary = "Get all menu items")
    public List<MenuItemResponse> getAllMenuItems() {
        return menuItemService.getAllMenuItems().stream()
                .map(menuItemMapper::toResponse)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get menu item by ID")
    public MenuItemResponse getMenuItemById(@PathVariable Long id) {
        return menuItemMapper.toResponse(menuItemService.getMenuItemById(id));
    }

    @GetMapping("/category/{categoryId}")
    @Operation(summary = "Get menu items by category")
    public List<MenuItemResponse> getMenuItemsByCategory(@PathVariable Long categoryId) {
        return menuItemService.getMenuItemsByCategory(categoryId).stream()
                .map(menuItemMapper::toResponse)
                .collect(Collectors.toList());
    }

    @PostMapping
    @Operation(summary = "Create a new menu item")
    public MenuItemResponse createMenuItem(@RequestBody AddMenuItemRequest request) {
        MenuItemEntity menuItem = new MenuItemEntity();
        menuItem.setName(request.getName());
        menuItem.setDescription(request.getDescription());
        menuItem.setPrice(request.getPrice());
        menuItem.setImageUrl(request.getImageUrl());
        menuItem.setAvailable(request.getAvailable());
        menuItem.setCategory(categoryService.getCategoryById(request.getCategoryId()));
        return menuItemMapper.toResponse(menuItemService.createMenuItem(menuItem));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update menu item")
    public MenuItemResponse updateMenuItem(@PathVariable Long id, @RequestBody AddMenuItemRequest request) {
        MenuItemEntity menuItemDetails = new MenuItemEntity();
        menuItemDetails.setName(request.getName());
        menuItemDetails.setDescription(request.getDescription());
        menuItemDetails.setPrice(request.getPrice());
        menuItemDetails.setImageUrl(request.getImageUrl());
        menuItemDetails.setAvailable(request.getAvailable());
        menuItemDetails.setCategory(categoryService.getCategoryById(request.getCategoryId()));
        return menuItemMapper.toResponse(menuItemService.updateMenuItem(id, menuItemDetails));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete menu item")
    public MessageResponse deleteMenuItem(@PathVariable Long id) {
        menuItemService.deleteMenuItem(id);
        return new MessageResponse("Menu item deleted successfully");
    }
}