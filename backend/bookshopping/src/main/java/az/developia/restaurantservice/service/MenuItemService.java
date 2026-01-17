package az.developia.restaurantservice.service;

import az.developia.restaurantservice.entity.MenuItemEntity;
import az.developia.restaurantservice.exception.CustomException;
import az.developia.restaurantservice.mapper.MenuItemMapper;
import az.developia.restaurantservice.repository.CategoryRepository;
import az.developia.restaurantservice.repository.MenuItemRepository;
import az.developia.restaurantservice.request.AddMenuItemRequest;
import az.developia.restaurantservice.request.UpdateMenuItemRequest;
import az.developia.restaurantservice.response.MenuItemResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MenuItemService {

    private final MenuItemRepository menuItemRepository;
    private final CategoryRepository categoryRepository;

    public MenuItemResponse addMenuItem(AddMenuItemRequest request) {
        if (!categoryRepository.existsById(request.getCategoryId())) {
            throw new CustomException("Category not found", "Bad Request", 400);
        }
        MenuItemEntity entity = MenuItemMapper.toEntity(request);
        entity.setCategory(categoryRepository.findById(request.getCategoryId()).orElse(null));
        entity = menuItemRepository.save(entity);
        return MenuItemMapper.toResponse(entity);
    }

    public MenuItemResponse updateMenuItem(Long id, UpdateMenuItemRequest request) {
        MenuItemEntity entity = menuItemRepository.findById(id)
                .orElseThrow(() -> new CustomException("Menu item not found", "Not Found", 404));
        if (!categoryRepository.existsById(request.getCategoryId())) {
            throw new CustomException("Category not found", "Bad Request", 400);
        }
        entity.setName(request.getName());
        entity.setDescription(request.getDescription());
        entity.setPrice(request.getPrice());
        entity.setCategory(categoryRepository.findById(request.getCategoryId()).orElse(null));
        entity = menuItemRepository.save(entity);
        return MenuItemMapper.toResponse(entity);
    }

    public void deleteMenuItem(Long id) {
        if (!menuItemRepository.existsById(id)) {
            throw new CustomException("Menu item not found", "Not Found", 404);
        }
        menuItemRepository.deleteById(id);
    }

    public Page<MenuItemResponse> getMenuItems(Pageable pageable, String name, Long categoryId, String sortBy, String sortDir) {
        Specification<MenuItemEntity> spec = Specification.where(null);
        if (name != null && !name.isEmpty()) {
            spec = spec.and((root, query, cb) -> cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%"));
        }
        if (categoryId != null) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("category").get("id"), categoryId));
        }
        Page<MenuItemEntity> entities = menuItemRepository.findAll(spec, pageable);
        return entities.map(MenuItemMapper::toResponse);
    }

    public List<MenuItemResponse> getMenuItemsByCategory(Long categoryId) {
        List<MenuItemEntity> entities = menuItemRepository.findAll((root, query, cb) -> cb.equal(root.get("category").get("id"), categoryId));
        return MenuItemMapper.toResponseList(entities);
    }
}