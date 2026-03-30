package com.mxPertz.service;

import com.mxPertz.entity.Product;
import com.mxPertz.reopsitory.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ProductService  {

    private final ProductRepository productRepository;
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
     }
    //Get all products
     public List<Product> findAll() {
         return (List<Product>) productRepository.findAll();
     }
     //Add New Product
     public Product addProduct(Product product) {
         return productRepository.save(product);
     }
     //Update Product
     public Product updateProduct(Product product) {
         return productRepository.save(product);
     }

    //Delete Product
    public String deleteProduct(Product product) {
        productRepository.delete(product);
        return "Product deleted successfully";
    }

    //Delete All Product
    public String deleteAllProduct() {
        productRepository.deleteAll();
        return "All Product deleted successfully";
    }

}



