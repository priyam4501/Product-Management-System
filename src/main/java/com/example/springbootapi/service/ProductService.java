package com.example.springbootapi.service;

import com.example.springbootapi.entity.Product;
import com.example.springbootapi.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    @Autowired
    public ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    //Save a product
    public Product saveProduct(Product product){
        return productRepository.save(product);
    }

    //Get all the products
    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }

    //Get one product by id
    public Optional<Product> getProductById(Long id){
        return productRepository.findById(id);
    }

    //Update a Product
    public Product updateProduct(Long id, Product updatedProduct){
        Optional<Product> existingProduct = productRepository.findById(id);

        if(existingProduct.isPresent()){
            Product product = existingProduct.get();
            product.setName(updatedProduct.getName());
            product.setPrice(updatedProduct.getPrice());
            product.setQuantity(updatedProduct.getQuantity());

            return productRepository.save(product);
        }else{
            throw new RuntimeException("Product Not Found");
        }
    }

    //Delete the product by Id

    public void deleteProduct(Long id){
        productRepository.deleteById(id);
    }


}
