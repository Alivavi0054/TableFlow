package az.developia.restaurantservice.service;

import az.developia.restaurantservice.entity.CategoryEntity;
import az.developia.restaurantservice.exception.CustomException;
import az.developia.restaurantservice.mapper.CategoryMapper;
import az.developia.restaurantservice.repository.CategoryRepository;
import az.developia.restaurantservice.request.AddCategoryRequest;
import az.developia.restaurantservice.response.CategoryResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryResponse addCategory(AddCategoryRequest request) {
        CategoryEntity entity = new CategoryEntity();
        entity.setName(request.getName());
        entity = categoryRepository.save(entity);
        return CategoryMapper.toDTO(entity);
    }

    public CategoryResponse updateCategory(Long id, AddCategoryRequest request) {
        CategoryEntity entity = categoryRepository.findById(id)
                .orElseThrow(() -> new CustomException("Category not found", "Not Found", 404));
        entity.setName(request.getName());
        entity = categoryRepository.save(entity);
        return CategoryMapper.toDTO(entity);
    }

    public void deleteCategory(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new CustomException("Category not found", "Not Found", 404);
        }
        categoryRepository.deleteById(id);
    }

    public List<CategoryResponse> findAll() {
        return CategoryMapper.toDTOList(categoryRepository.findAll());
    }
}
