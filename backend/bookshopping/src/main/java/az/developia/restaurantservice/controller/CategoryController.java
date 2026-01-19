package az.developia.restaurantservice.controller;

import az.developia.restaurantservice.request.AddCategoryRequest;
import az.developia.restaurantservice.response.CategoryResponse;
import az.developia.restaurantservice.response.MessageResponse;
import az.developia.restaurantservice.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CategoryController {

    private final CategoryService categoryService;

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADD_PRODUCT')")
    @Operation(summary = "Add a new category")
    public CategoryResponse addCategory(@RequestBody @Valid AddCategoryRequest request) {
        return categoryService.addCategory(request);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADD_PRODUCT')")
    @Operation(summary = "Update category")
    public CategoryResponse updateCategory(@PathVariable Long id, @RequestBody @Valid AddCategoryRequest request) {
        return categoryService.updateCategory(id, request);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADD_PRODUCT')")
    @Operation(summary = "Delete category")
    public MessageResponse deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return new MessageResponse("Category deleted successfully");
    }

    @GetMapping
    @Operation(summary = "Get all categories")
    public List<CategoryResponse> findAll() {
        return categoryService.findAll();
    }
}
