package com.air.productservice.controller;

import com.air.productservice.entity.Product;
import com.air.productservice.entity.ProductResponseVO;
import com.air.productservice.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService productService;

    @GetMapping("/{prodId}")
    public ResponseEntity<Product> getProductById(@PathVariable String prodId){
        Product product=productService.getProductOfId(prodId);
        return new ResponseEntity<>(product, HttpStatus.OK);
    }
    @GetMapping(path = "/")
    public ResponseEntity<List<Product>> getAllProducts(){
        List<Product> ProductList=productService.getAllProducts();
        return new ResponseEntity<>(ProductList,HttpStatus.OK);
    }

    @PostMapping("/")
    public ResponseEntity<ProductResponseVO> createNewProduct(@RequestBody Product product){
        ProductResponseVO productResponse=productService.genProduct(product);
        return new ResponseEntity<>(productResponse, HttpStatus.CREATED);
    }

    @PutMapping("/{prodId}")
    public ResponseEntity<ProductResponseVO> updateProduct(@PathVariable String prodId,@RequestBody Product product){
        ProductResponseVO updatedProduct=productService.updateProduct(prodId,product);
        return new ResponseEntity<>(updatedProduct,HttpStatus.OK);

    }

    @DeleteMapping("/{prodId}")
    public ResponseEntity<ProductResponseVO> deleteProduct(@PathVariable String prodId ){
        ProductResponseVO deletedProduct=productService.deleteProductOfId(prodId);
        return new ResponseEntity<>(deletedProduct,HttpStatus.OK);

    }
}
