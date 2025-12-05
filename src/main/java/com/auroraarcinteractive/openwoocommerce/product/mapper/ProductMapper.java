package com.auroraarcinteractive.openwoocommerce.product.mapper;

import com.auroraarcinteractive.openwoocommerce.product.domain.Product;
import com.auroraarcinteractive.openwoocommerce.product.domain.ProductStatus;
import com.auroraarcinteractive.openwoocommerce.product.domain.ProductType;
import com.auroraarcinteractive.openwoocommerce.product.dto.ProductCreateRequest;
import com.auroraarcinteractive.openwoocommerce.product.dto.ProductDto;
import com.auroraarcinteractive.openwoocommerce.product.dto.ProductUpdateRequest;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

/**
 * MapStruct mapper để convert giữa Product entity và DTOs.
 *
 * @author Open WooCommerce Team
 */
@Mapper(
    componentModel = "spring",
    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface ProductMapper {
    
    ProductDto toDto(Product product);
    
    List<ProductDto> toDtoList(List<Product> products);
    
    default Product toEntity(ProductCreateRequest request) {
        if (request == null) {
            return null;
        }
        
        Product.ProductBuilder builder = Product.builder()
            .name(request.name())
            .description(request.description())
            .shortDescription(request.shortDescription())
            .regularPrice(request.regularPrice())
            .salePrice(request.salePrice())
            .sku(request.sku())
            .status(request.status() != null ? ProductStatus.valueOf(request.status()) : ProductStatus.DRAFT)
            .productType(request.productType() != null ? ProductType.valueOf(request.productType()) : ProductType.SIMPLE)
            .stockQuantity(request.stockQuantity())
            .manageStock(request.manageStock() != null ? request.manageStock() : false)
            .featured(request.featured() != null ? request.featured() : false)
            .weight(request.weight())
            .length(request.length())
            .width(request.width())
            .height(request.height())
            .inStock(true);
        
        // Map images nếu có
        if (request.images() != null && !request.images().isEmpty()) {
            builder.images(request.images().stream()
                .map(url -> com.auroraarcinteractive.openwoocommerce.product.domain.ProductImage.builder()
                    .url(url)
                    .displayOrder(0)
                    .build())
                .toList());
        }
        
        return builder.build();
    }
    
    void updateEntity(ProductUpdateRequest request, @MappingTarget Product product);
}




