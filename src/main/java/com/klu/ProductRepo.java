package com.klu;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface ProductRepo extends JpaRepository<Product, Long> {

    // Existing
    List<Product> findByCategory(String category);

    List<Product> findByCategoryAndPriceGreaterThan(String category, double price);

    // -------- Additional Derived Queries --------

    List<Product> findByCategoryOrName(String category, String name);

    List<Product> findByPriceBetween(double min, double max);

    List<Product> findByNameLike(String pattern);

    List<Product> findByPriceGreaterThan(double price);

    long countByCategory(String category);

    boolean existsByName(String name);

    @Transactional
    void deleteByName(String name);

    // JPQL Sorting
    @Query("SELECT p FROM Product p ORDER BY p.price ASC")
    List<Product> sortByPrice();
}
