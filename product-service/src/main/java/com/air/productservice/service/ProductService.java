package com.air.productservice.service;

import com.air.productservice.entity.Product;
import com.air.productservice.entity.ProductResponseVO;
import com.air.productservice.repository.ProductRepository;
import jakarta.validation.Valid;
import jakarta.ws.rs.NotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    private ProductResponseVO productResponseVO;

    public Product getProductOfId(String prodId){
            Optional<Product> optionalProduct=productRepository.findById(prodId);
            if(optionalProduct.isPresent()){
                return optionalProduct.get();

            }else{
                throw new RuntimeException("Product of id: "+prodId+" not found");
            }
    }
    public List<Product> getAllProducts() {
        try {
            return productRepository.findAll();
        } catch (Exception e) {
            throw new NotFoundException(e.getMessage()+" NO product record in db");
        }
    }

//    public List<Product> getSearchProducts(String prodName) {
//        try {
//            return productRepository.findByProdName(prodName);
//        } catch (Exception e) {
//            throw new NotFoundException(e.getMessage()+" NO product record in db");
//        }
//    }
    public ProductResponseVO genProduct(@Valid Product product) {
        try {

            Product newProduct = productRepository.save(product);
            if (newProduct.getProdId() != null) {
                productResponseVO = ProductResponseVO
                        .builder()
                        .message("Product added successfully.")
                        .timeStamp(System.currentTimeMillis())
                        .product(newProduct)
                        .build();
            } else {
                productResponseVO = ProductResponseVO
                        .builder()
                        .message("Something broken while adding Product")
                        .timeStamp(System.currentTimeMillis())
                        .product(newProduct)
                        .build();
            }
            return productResponseVO;
        } catch (Exception e) {
            throw new RuntimeException("Failed to add product due to a database processing error.");
        }
    }
    public ProductResponseVO updateProduct(String prodId,@Valid Product product){
        try{
            Optional<Product> optionalProduct=productRepository.findById(prodId);

            return productResponseVO = optionalProduct.map(existingProduct -> {
                existingProduct.setProdName(product.getProdName());
                existingProduct.setCategory(product.getCategory());
                existingProduct.setPrice(product.getPrice());
                existingProduct.setAttributes(product.getAttributes());
                productRepository.save(existingProduct);

                return ProductResponseVO.builder()
                        .message("Product updated successfully")
                        .product(existingProduct)
                        .timeStamp(System.currentTimeMillis())
                        .build();
            }).orElseGet(() ->
                   ProductResponseVO.builder()
                            .message("Product update failed: Product not found")
                            .timeStamp(System.currentTimeMillis())
                            .build()
            );
        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }

    }
    public ProductResponseVO deleteProductOfId(String prodId){

        try{
            Optional<Product> optionalProduct=productRepository.findById(prodId);
            optionalProduct.ifPresentOrElse((existingProduct)-> {
                productRepository.delete(existingProduct);
                productResponseVO=ProductResponseVO.builder()
                        .message("Product deleted successfully")
                        .product(existingProduct)
                        .timeStamp(System.currentTimeMillis())
                        .build();
            },
                    () ->ProductResponseVO.builder()
                    .message("Product deletion failed: Product not found")
                    .timeStamp(System.currentTimeMillis())
                    .build()
            );
            return productResponseVO;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
