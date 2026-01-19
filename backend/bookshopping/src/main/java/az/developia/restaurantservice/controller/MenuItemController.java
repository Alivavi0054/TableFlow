package az.developia.restaurantservice.controller;

import az.developia.restaurantservice.request.AddMenuItemRequest;
import az.developia.restaurantservice.request.UpdateMenuItemRequest;
import az.developia.restaurantservice.response.MenuItemResponse;
import az.developia.restaurantservice.response.MessageResponse;
import az.developia.restaurantservice.service.MenuItemService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/menu-items")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class MenuItemController {

    private final MenuItemService menuItemService;

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADD_PRODUCT')")
    @Operation(summary = "Add a new menu item")
    public MenuItemResponse addMenuItem(@RequestBody @Valid AddMenuItemRequest request) {
        return menuItemService.addMenuItem(request);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADD_PRODUCT')")
    @Operation(summary = "Update menu item")
    public MenuItemResponse updateMenuItem(@PathVariable Long id, @RequestBody @Valid UpdateMenuItemRequest request) {
        return menuItemService.updateMenuItem(id, request);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADD_PRODUCT')")
    @Operation(summary = "Delete menu item")
    public MessageResponse deleteMenuItem(@PathVariable Long id) {
        menuItemService.deleteMenuItem(id);
        return new MessageResponse("Menu item deleted successfully");
    }

    @GetMapping
    @Operation(summary = "Get menu items with pagination and search")
    public Page<MenuItemResponse> getMenuItems(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return menuItemService.getMenuItems(pageable, name, categoryId, sortBy, sortDir);
    }

    @GetMapping("/category/{categoryId}")
    @Operation(summary = "Get menu items by category")
    public List<MenuItemResponse> getMenuItemsByCategory(@PathVariable Long categoryId) {
        return menuItemService.getMenuItemsByCategory(categoryId);
    }
}