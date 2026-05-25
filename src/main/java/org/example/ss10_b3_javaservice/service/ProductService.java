package org.example.ss10_b3_javaservice.service;

import jakarta.persistence.LockTimeoutException;
import lombok.extern.slf4j.Slf4j;
import org.example.ss10_b3_javaservice.model.dto.ProductCreateDTO;
import org.example.ss10_b3_javaservice.model.entity.Product;
import org.example.ss10_b3_javaservice.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public ResponseEntity<?> createProduct(ProductCreateDTO productCreateDTO) {
        log.info("Yeu cau tao hang hoa moi voi sku {} va so luong {}",
                productCreateDTO.getSku(), productCreateDTO.getQuantity());
        try {
            if (productRepository.existsBySku(productCreateDTO.getSku())) {
                log.warn("Hang hoa voi sku {} da ton tai", productCreateDTO.getSku());
                return new ResponseEntity<>("Ma SKU da ton tai", HttpStatus.CONFLICT);
            }

            Product product = new Product();
            product.setName(productCreateDTO.getName());
            product.setQuantity(productCreateDTO.getQuantity());
            product.setSku(productCreateDTO.getSku());

            Product savedProduct = productRepository.save(product);
            log.info("Tao hang hoa thanh cong voi id {} va sku {}", savedProduct.getId(), savedProduct.getSku());
            return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
        } catch (DataAccessException | LockTimeoutException e) {
            log.error("Loi database khi tao hang hoa sku {}", productCreateDTO.getSku(), e);
            return new ResponseEntity<>("Loi database: " + e.getMessage(), HttpStatus.SERVICE_UNAVAILABLE);
        } catch (Exception e) {
            log.error("Loi he thong khi tao hang hoa sku {}", productCreateDTO.getSku(), e);
            return new ResponseEntity<>("Loi he thong: " + e.getMessage(), HttpStatus.SERVICE_UNAVAILABLE);
        }
    }
}
