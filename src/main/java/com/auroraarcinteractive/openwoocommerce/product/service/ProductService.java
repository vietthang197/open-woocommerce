package com.auroraarcinteractive.openwoocommerce.product.service;

import com.auroraarcinteractive.openwoocommerce.common.events.ProductCreatedEvent;
import com.auroraarcinteractive.openwoocommerce.common.events.ProductDeletedEvent;
import com.auroraarcinteractive.openwoocommerce.common.events.ProductUpdatedEvent;
import com.auroraarcinteractive.openwoocommerce.common.exceptions.ResourceNotFoundException;
import com.auroraarcinteractive.openwoocommerce.product.domain.Product;
import com.auroraarcinteractive.openwoocommerce.product.domain.ProductStatus;
import com.auroraarcinteractive.openwoocommerce.product.dto.ProductCreateRequest;
import com.auroraarcinteractive.openwoocommerce.product.dto.ProductDto;
import com.auroraarcinteractive.openwoocommerce.product.dto.ProductUpdateRequest;
import com.auroraarcinteractive.openwoocommerce.product.mapper.ProductMapper;
import com.auroraarcinteractive.openwoocommerce.product.repository.CategoryRepository;
import com.auroraarcinteractive.openwoocommerce.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Service layer cho Product module.
 *
 * @author Open WooCommerce Team
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProductService {
    
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;
    private final ApplicationEventPublisher eventPublisher;
    
    /**
     * Lấy tất cả products với pagination.
     */
    @Cacheable(value = "products", key = "#status + '-' + #pageable.pageNumber + '-' + #pageable.pageSize")
    public Page<ProductDto> findAll(String status, Pageable pageable) {
        Page<Product> products;
        
        if (status != null && !status.isEmpty()) {
            products = productRepository.findByStatus(ProductStatus.valueOf(status.toUpperCase()), pageable);
        } else {
            products = productRepository.findAll(pageable);
        }
        
        return products.map(productMapper::toDto);
    }
    
    /**
     * Tìm product theo ID.
     */
    @Cacheable(value = "products", key = "'id-' + #id")
    public ProductDto findById(Long id) {
        Product product = productRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Product", "id", id));
        return productMapper.toDto(product);
    }
    
    /**
     * Tìm product theo SKU.
     */
    @Cacheable(value = "products", key = "'sku-' + #sku")
    public ProductDto findBySku(String sku) {
        Product product = productRepository.findBySku(sku)
            .orElseThrow(() -> new ResourceNotFoundException("Product", "sku", sku));
        return productMapper.toDto(product);
    }
    
    /**
     * Tìm kiếm products theo keyword.
     */
    public Page<ProductDto> search(String keyword, Pageable pageable) {
        Page<Product> products = productRepository.search(keyword, pageable);
        return products.map(productMapper::toDto);
    }
    
    /**
     * Lấy các products có stock thấp.
     */
    public Page<ProductDto> findLowStockProducts(Pageable pageable) {
        Page<Product> products = productRepository.findLowStockProducts(pageable);
        return products.map(productMapper::toDto);
    }
    
    /**
     * Tạo mới product.
     */
    @Transactional
    @CacheEvict(value = "products", allEntries = true)
    public ProductDto create(ProductCreateRequest request) {
        // Validate SKU uniqueness
        Optional<Product> existingProduct = productRepository.findBySku(request.sku());
        if (existingProduct.isPresent()) {
            throw new IllegalArgumentException("Product with SKU " + request.sku() + " already exists");
        }
        
        Product product = productMapper.toEntity(request);
        
        // Assign categories if provided
        if (request.categoryIds() != null && !request.categoryIds().isEmpty()) {
            product.getCategories().clear();
            request.categoryIds().forEach(categoryId -> {
                categoryRepository.findById(categoryId).ifPresent(product.getCategories()::add);
            });
        }
        
        Product saved = productRepository.save(product);
        
        // Publish event for other modules
        eventPublisher.publishEvent(new ProductCreatedEvent(
            saved.getId(),
            saved.getName(),
            saved.getSku(),
            saved.getRegularPrice(),
            saved.getStatus().name()
        ));
        
        log.info("Product created: id={}, name={}, sku={}", saved.getId(), saved.getName(), saved.getSku());
        return productMapper.toDto(saved);
    }
    
    /**
     * Cập nhật product.
     */
    @Transactional
    @CacheEvict(value = "products", allEntries = true)
    public ProductDto update(Long id, ProductUpdateRequest request) {
        Product product = productRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Product", "id", id));
        
        productMapper.updateEntity(request, product);
        
        // Update categories if provided
        if (request.categoryIds() != null && !request.categoryIds().isEmpty()) {
            product.getCategories().clear();
            request.categoryIds().forEach(categoryId -> {
                categoryRepository.findById(categoryId).ifPresent(product.getCategories()::add);
            });
        }
        
        Product saved = productRepository.save(product);
        
        // Publish event
        eventPublisher.publishEvent(new ProductUpdatedEvent(
            saved.getId(),
            saved.getName(),
            saved.getRegularPrice(),
            saved.getStatus().name()
        ));
        
        log.info("Product updated: id={}, name={}", saved.getId(), saved.getName());
        return productMapper.toDto(saved);
    }
    
    /**
     * Xóa product.
     */
    @Transactional
    @CacheEvict(value = "products", allEntries = true)
    public void delete(Long id) {
        Product product = productRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Product", "id", id));
        
        String productName = product.getName();
        productRepository.delete(product);
        
        // Publish event
        eventPublisher.publishEvent(new ProductDeletedEvent(id, productName));
        
        log.info("Product deleted: id={}, name={}", id, productName);
    }
}




