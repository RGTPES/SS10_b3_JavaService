package org.example.ss10_b3_javaservice.repository;

import org.example.ss10_b3_javaservice.model.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findBySku(String sku);

    boolean existsBySku(String sku);

    @Query("select p.quantity from Product p where p.sku = :sku")
    Optional<Long> findQuantityBySku(@Param("sku") String sku);

    List<Product> findByQuantityLessThan(Long quantity);

    @Modifying
    @Query("update Product p set p.quantity = p.quantity + :quantity where p.sku = :sku")
    int increaseQuantityBySku(@Param("sku") String sku, @Param("quantity") Long quantity);

    @Modifying
    @Query("update Product p set p.quantity = p.quantity - :quantity where p.sku = :sku and p.quantity >= :quantity")
    int decreaseQuantityBySkuIfEnough(@Param("sku") String sku, @Param("quantity") Long quantity);
}
