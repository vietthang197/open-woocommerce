package com.auroraarcinteractive.openwoocommerce.product.service;

import com.auroraarcinteractive.openwoocommerce.common.exceptions.ResourceNotFoundException;
import com.auroraarcinteractive.openwoocommerce.product.domain.Category;
import com.auroraarcinteractive.openwoocommerce.product.dto.CategoryCreateRequest;
import com.auroraarcinteractive.openwoocommerce.product.dto.CategoryDto;
import com.auroraarcinteractive.openwoocommerce.product.dto.CategoryUpdateRequest;
import com.auroraarcinteractive.openwoocommerce.product.mapper.CategoryMapper;
import com.auroraarcinteractive.openwoocommerce.product.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Cacheable("categories")
    public List<CategoryDto> getRootCategories() {
        return categoryMapper.toDtoList(categoryRepository.findByParentIsNull());
    }

    public List<CategoryDto> getChildren(Long parentId) {
        Category parent = categoryRepository.findById(parentId)
            .orElseThrow(() -> new ResourceNotFoundException("Category", "id", parentId));
        return categoryMapper.toDtoList(categoryRepository.findByParent(parent));
    }

    public CategoryDto findById(Long id) {
        Category category = categoryRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Category", "id", id));
        return categoryMapper.toDto(category);
    }

    @Transactional
    @CacheEvict(value = "categories", allEntries = true)
    public CategoryDto create(CategoryCreateRequest request) {
        Category category = categoryMapper.toEntity(request);
        if (request.parentId() != null) {
            Category parent = categoryRepository.findById(request.parentId())
                .orElseThrow(() -> new ResourceNotFoundException("Category", "id", request.parentId()));
            category.setParent(parent);
        }
        Category saved = categoryRepository.save(category);
        log.info("Category created: id={}, name={}", saved.getId(), saved.getName());
        return categoryMapper.toDto(saved);
    }

    @Transactional
    @CacheEvict(value = "categories", allEntries = true)
    public CategoryDto update(Long id, CategoryUpdateRequest request) {
        Category category = categoryRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Category", "id", id));

        categoryMapper.updateEntity(request, category);

        if (request.parentId() != null) {
            Category parent = categoryRepository.findById(request.parentId())
                .orElseThrow(() -> new ResourceNotFoundException("Category", "id", request.parentId()));
            category.setParent(parent);
        }

        Category saved = categoryRepository.save(category);
        log.info("Category updated: id={}, name={}", saved.getId(), saved.getName());
        return categoryMapper.toDto(saved);
    }

    @Transactional
    @CacheEvict(value = "categories", allEntries = true)
    public void delete(Long id) {
        Category category = categoryRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Category", "id", id));
        categoryRepository.delete(category);
        log.info("Category deleted: id={}, name={}", id, category.getName());
    }
}





