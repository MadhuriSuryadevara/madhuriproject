package com.example.userdemo.repository;

import com.example.userdemo.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.util.List;
import java.util.Optional;
@EnableJpaRepositories
public interface ProductRepository extends JpaRepository<ProductEntity,Long> {

    List<ProductEntity> findByIsActiveTrue();
    Optional<ProductEntity> findByIdAndIsActiveTrue(Long id);
    List<ProductEntity> findByCategoryAndIsActiveTrue(String category);

    List<ProductEntity> findByCategoryId(Long categoryId);
    Long countByCategoryId(Long categoryId);

    boolean existsBySku(String sku);
}
