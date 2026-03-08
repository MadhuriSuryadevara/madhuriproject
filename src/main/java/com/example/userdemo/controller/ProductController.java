package com.example.userdemo.controller;

import com.example.userdemo.dto.ProductRequest;
import com.example.userdemo.dto.ProductResponse;
import com.example.userdemo.service.ProductService;
import com.example.userdemo.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/products")
public class ProductController
{
    public final ProductService productService;


    public ProductController(ProductService productService){
        this.productService = productService;

    }

    @PostMapping("/addproduct")
    public ResponseEntity<ProductResponse> addProduct(@RequestBody ProductRequest productRequest){
        ProductResponse response = productService.addProduct(productRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @PutMapping("/updateproduct/{id}")
    public ResponseEntity<ProductResponse> updateProduct(@PathVariable Long id, @RequestBody ProductRequest productRequest){
        ProductResponse response = productService.updateProduct(id,productRequest);
        return ResponseEntity.ok(response);
    }
    @GetMapping("/getallproducts")
    public ResponseEntity<List<ProductResponse>> getProducts(){
        List<ProductResponse> response = productService.getAllProducts();
        return ResponseEntity.ok(response);
    }
    @DeleteMapping("/deleteproduct")
    public ResponseEntity<ProductResponse> deleteProducts(@PathVariable Long id){
       productService.deleteProduct(id);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Product deleted successfully");

        return ResponseEntity.ok((ProductResponse) response);
    }
    @GetMapping("/getbyid/{id}")
    public ResponseEntity<ProductResponse> getById(@PathVariable Long id){
        ProductResponse productResponse = productService.getById(id);
        return ResponseEntity.ok(productResponse);
    }
    @GetMapping("/getbycategory/{category}")
    public ResponseEntity<List<ProductResponse>> getByCategory(@PathVariable String category){
        List<ProductResponse> response = productService.getByCategory(category);
        return ResponseEntity.ok(response);
    }


}
