package com.example.userdemo.service;

import com.example.userdemo.dto.ProductRequest;
import com.example.userdemo.dto.ProductResponse;
import com.example.userdemo.entity.ProductEntity;
import com.example.userdemo.exception.InvalidProductDataException;
import com.example.userdemo.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;


    public ProductService(ProductRepository productRepository){

        this.productRepository = productRepository;
    }
    private  void validateProductData(ProductRequest request) {

        if (request.getName() == null || request.getName().trim().isEmpty()) {
            throw new InvalidProductDataException("Product Name can not be empty");
        }
        if (request.getName().length() > 200) {
            throw new InvalidProductDataException("Product name can not be more than 200 charecters");
        }
        if (request.getPrice() == null) {
            throw new InvalidProductDataException("Product price is required");
        }

        if (request.getPrice().compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidProductDataException("Product price must be greater than zero");
        }


    }

    public ProductResponse addProduct(ProductRequest request){

        validateProductData(request);
        if (request.getSku()!=null && productRepository.existsBySku(request.getSku())){
            throw new InvalidProductDataException("SKU Id already exists");
        }
        ProductEntity productEntity = new ProductEntity();
        productEntity.setName(request.getName());
        productEntity.setDescription(request.getDescription());
        productEntity.setPrice(request.getPrice());
        productEntity.setStockQuantity(request.getStockQuantity());
        productEntity.setCategory(request.getCategory());
        productEntity.setBrand(request.getBrand());
        productEntity.setSku(request.getSku());
        productEntity.setIsActive(true);

        ProductEntity savedproducts = productRepository.save(productEntity);


       return new ProductResponse(savedproducts.getId(),savedproducts.getName(),savedproducts.getDescription(),savedproducts.getPrice(),savedproducts.getStockQuantity(),savedproducts.getCategory(),savedproducts.getBrand(),savedproducts.getSku(),savedproducts.getIsActive(),savedproducts.getCreatedAt(),savedproducts.getUpdatedAt());
    }

    public ProductResponse updateProduct(Long id, ProductRequest productRequest){
        ProductEntity productEntity = (productRepository.findByIdAndIsActiveTrue(id).
                orElseThrow(() -> new InvalidProductDataException("id is not available")));

        if (productRequest.getName()!=null && !productRequest.getName().trim().isEmpty()){
            productEntity.setName(productRequest.getName());

        }
        if (productRequest.getDescription()!=null){
            productEntity.setDescription(productRequest.getDescription());
        }
        if (productRequest.getPrice()!=null){
            productEntity.setPrice(productRequest.getPrice());
        }
        if (productRequest.getStockQuantity()!=null){
            productEntity.setStockQuantity(productRequest.getStockQuantity());
        }
        if ((productRequest.getBrand()!=null)){
            productEntity.setBrand(productRequest.getBrand());
        }
        if (productRequest.getCategory()!=null){
            productEntity.setCategory(productRequest.getCategory());
        }
        if (productRequest.getSku()!=null){
            productEntity.setSku(productRequest.getSku());
        }
        ProductEntity product = productRepository.save(productEntity);
        System.out.println("product update for "+product.getName());
        return mapToResponse(product);
    }

public ProductResponse deleteProduct(Long id){
    ProductEntity productEntity = (productRepository.findByIdAndIsActiveTrue(id).
            orElseThrow(() -> new InvalidProductDataException("id is not available")));

    if (!productEntity.getIsActive()){
        throw new InvalidProductDataException("Product is already deletded");

    }
    productEntity.setIsActive(false);
    productEntity.setDeletedAt(LocalDateTime.now());

    productRepository.save(productEntity);


    return mapToResponse(productEntity);
}
    public ProductResponse getById(Long id){
        ProductEntity productEntity = productRepository.findByIdAndIsActiveTrue(id).orElseThrow(()-> new InvalidProductDataException("details not found"));
        return mapToResponse(productEntity);
    }

    public List<ProductResponse> getAllProducts(){
        List<ProductEntity> productEntities = productRepository.findByIsActiveTrue();
        return productEntities.stream()
                .map(this::mapToResponse)
                .toList();
    }
    public List<ProductResponse> getByCategory(String category){
        List<ProductEntity> productEntities = productRepository.findByCategoryAndIsActiveTrue(category);
        return productEntities.stream()
                .map(this::mapToResponse)
                .toList();
    }

    public ProductResponse mapToResponse(ProductEntity productEntity){
        return new ProductResponse(productEntity.getId(),
                productEntity.getName(),
                productEntity.getDescription(),
                productEntity.getPrice(),
                productEntity.getStockQuantity(),
                productEntity.getCategory(),
                productEntity.getBrand(),
                productEntity.getSku(),
                productEntity.getIsActive(),
                productEntity.getCreatedAt(),
                productEntity.getUpdatedAt());

    }
}
