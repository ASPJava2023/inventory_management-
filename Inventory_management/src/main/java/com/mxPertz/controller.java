package com.mxPertz;

import com.mxPertz.entity.Product;
import com.mxPertz.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Product")
@CrossOrigin(origins = "http://localhost:5173")

public class controller {

    private final ProductService productService;

    public controller(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/getAllProducts")
    public ResponseEntity<List<Product>> findAll() {
        return ResponseEntity.ok(productService.findAll());
    }

    //Req 1.Add products to the inventory
    @PostMapping("/addProduct")
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {
        return ResponseEntity.ok(productService.addProduct(product));
    }

    //2.Update product quantities
    @PutMapping("/updateProduct")
    public ResponseEntity<Product> updateProduct(@RequestBody Product product) {
        return ResponseEntity.ok(productService.updateProduct(product));
    }
    //Remove given product from the inventory
        @DeleteMapping("/deleteProduct")
    public ResponseEntity<String> deleteProduct(@RequestBody Product product) {
        return ResponseEntity.ok(productService.deleteProduct(product));
    }
    //Remove all products from the inventory
    @DeleteMapping("/deleteAllProduct")
    public ResponseEntity<String> deleteAllProduct() {
        return ResponseEntity.ok(productService.deleteAllProduct());
    }
}
