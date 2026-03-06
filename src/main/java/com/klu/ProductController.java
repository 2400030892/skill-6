package com.klu;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("/products")
public class ProductController {

    @Autowired
    ProductRepo repo;

    // =========================
    // CREATE
    // =========================
    @PostMapping("/add")
    public Product addProduct(@RequestBody Product product) {
        return repo.save(product);
    }

    // =========================
    // READ
    // =========================

    // Get All Products
    @GetMapping("/all")
    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    // Get Product By ID
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }

    // Find By Category
    @GetMapping("/category/{category}")
    public List<Product> displaybycategory(@PathVariable String category) {
        return repo.findByCategory(category);
    }

    // Find By Category AND Price Greater Than
    @GetMapping("/category/{category}/price/{price}")
    public List<Product> displaybycategoryprice(
            @PathVariable String category,
            @PathVariable double price) {

        return repo.findByCategoryAndPriceGreaterThan(category, price);
    }

    // Find By Category OR Name
    @GetMapping("/or")
    public List<Product> byCategoryOrName(
            @RequestParam String category,
            @RequestParam String name) {

        return repo.findByCategoryOrName(category, name);
    }

    // Find By Price Between
    @GetMapping("/filter")
    public List<Product> findBetween(
            @RequestParam double min,
            @RequestParam double max) {

        return repo.findByPriceBetween(min, max);
    }

    // Find By Name Like
    @GetMapping("/search")
    public List<Product> searchByName(@RequestParam String keyword) {
        return repo.findByNameLike("%" + keyword + "%");
    }

    // Find Price Greater Than
    @GetMapping("/expensive/{price}")
    public List<Product> expensiveProducts(@PathVariable double price) {
        return repo.findByPriceGreaterThan(price);
    }

    // Count By Category
    @GetMapping("/count/{category}")
    public long countProducts(@PathVariable String category) {
        return repo.countByCategory(category);
    }

    // Exists By Name
    @GetMapping("/exists/{name}")
    public boolean existsProduct(@PathVariable String name) {
        return repo.existsByName(name);
    }

    // =========================
    // UPDATE
    // =========================
    @PutMapping("/update/{id}")
    public Product updateProduct(
            @PathVariable Long id,
            @RequestBody Product product) {

        Product existing = repo.findById(id).orElse(null);

        if (existing != null) {
            existing.setName(product.getName());
            existing.setCategory(product.getCategory());
            existing.setPrice(product.getPrice());
            return repo.save(existing);
        }

        return null;
    }

    // =========================
    // DELETE
    // =========================

    // Delete By ID
    @DeleteMapping("/delete/id/{id}")
    public String deleteById(@PathVariable Long id) {
        repo.deleteById(id);
        return "Product deleted successfully";
    }

    // Delete By Name
    @DeleteMapping("/delete/{name}")
    public String deleteByName(@PathVariable String name) {
        repo.deleteByName(name);
        return "Product deleted successfully";
    }

    // =========================
    // JPQL Sorting
    // =========================
    @GetMapping("/sorted")
    public List<Product> sortedProducts() {
        return repo.sortByPrice();
    }
}
