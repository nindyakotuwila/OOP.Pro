
package uk.ac.westminster.products_api;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class ProductController {

    private final ProductService productService;

    // Constructor injection
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Get all products
    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productService.findAll();
    }

    // Get product by ID
    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.findById(id);
    }

    // Create a new product
    @PostMapping("/products")
    public Product createProduct(@RequestBody DigitalProduct product) {
        return productService.addProduct(product);
    }

    // Delete product by ID
    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }
}
