package re.com.controller;

import org.springframework.web.bind.annotation.*;
import re.com.model.Product;
import re.com.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // GET all
    @GetMapping
    public List<Product> getAll() {
        return productService.findAll();
    }

    // GET by id
    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        return productService.findById(id);
    }

    // POST add
    @PostMapping
    public Product add(@RequestBody Product product) {
        return productService.save(product);
    }

    // PUT update
    @PutMapping("/edit/{id}")
    public Product update(@PathVariable Long id, @RequestBody Product product) {
        return productService.update(id, product);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        productService.delete(id);
        return "Deleted product id = " + id;
    }
}
