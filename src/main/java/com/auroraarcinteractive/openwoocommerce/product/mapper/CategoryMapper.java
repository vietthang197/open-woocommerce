package com.auroraarcinteractive.openwoocommerce.product.mapper;

import com.auroraarcinteractive.openwoocommerce.product.domain.Category;
import com.auroraarcinteractive.openwoocommerce.product.dto.CategoryCreateRequest;
import com.auroraarcinteractive.openwoocommerce.product.dto.CategoryDto;
import com.auroraarcinteractive.openwoocommerce.product.dto.CategoryUpdateRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface CategoryMapper {

    @Mapping(target = "parentId", expression = "java(category.getParent() != null ? category.getParent().getId() : null)")
    @Mapping(target = "parentName", expression = "java(category.getParent() != null ? category.getParent().getName() : null)")
    CategoryDto toDto(Category category);

    List<CategoryDto> toDtoList(List<Category> categories);

    default Category toEntity(CategoryCreateRequest request) {
        if (request == null) return null;
        return Category.builder()
            .slug(request.slug())
            .name(request.name())
            .description(request.description())
            .displayOrder(request.displayOrder())
            .build();
    }

    void updateEntity(CategoryUpdateRequest request, @MappingTarget Category category);
}





