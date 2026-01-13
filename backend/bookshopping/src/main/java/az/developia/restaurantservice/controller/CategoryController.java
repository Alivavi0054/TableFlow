package az.developia.restaurantservice.controller;

import az.developia.restaurantservice.entity.CategoryEntity;
import az.developia.restaurantservice.mapper.CategoryMapper;
import az.developia.restaurantservice.request.AddCategoryRequest;
import az.developia.restaurantservice.response.CategoryResponse;
import az.developia.restaurantservice.response.MessageResponse;
import az.developia.restaurantservice.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CategoryController {

    private final CategoryService categoryService;
    private final CategoryMapper categoryMapper;

    @GetMapping
    @Operation(summary = "Get all categories")
    public List<CategoryResponse> getAllCategories() {
        return categoryService.getAllCategories().stream()
                .map(categoryMapper::toResponse)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get category by ID")
    public CategoryResponse getCategoryById(@PathVariable Long id) {
        return categoryMapper.toResponse(categoryService.getCategoryById(id));
    }

    @PostMapping
    @Operation(summary = "Create a new category")
    public CategoryResponse createCategory(@RequestBody AddCategoryRequest request) {
        CategoryEntity category = new CategoryEntity();
        category.setName(request.getName());
        category.setDescription(request.getDescription());
        return categoryMapper.toResponse(categoryService.createCategory(category));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update category")
    public CategoryResponse updateCategory(@PathVariable Long id, @RequestBody AddCategoryRequest request) {
        CategoryEntity categoryDetails = new CategoryEntity();
        categoryDetails.setName(request.getName());
        categoryDetails.setDescription(request.getDescription());
        return categoryMapper.toResponse(categoryService.updateCategory(id, categoryDetails));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete category")
    public MessageResponse deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return new MessageResponse("Category deleted successfully");
    }
}