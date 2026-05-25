package org.example.ss10_b3_javaservice.service;

import lombok.extern.slf4j.Slf4j;
import org.example.ss10_b3_javaservice.model.dto.InventoryRequestDTO;
import org.example.ss10_b3_javaservice.model.entity.Product;
import org.example.ss10_b3_javaservice.model.entity.WarehouseKeeper;
import org.example.ss10_b3_javaservice.repository.ProductRepository;
import org.example.ss10_b3_javaservice.repository.WarehouseKeeperRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
public class InventoryService {
    private static final long LOW_STOCK_LIMIT = 5L;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private WarehouseKeeperRepository warehouseKeeperRepository;

    @Transactional
    public ResponseEntity<?> importProduct(InventoryRequestDTO inventoryRequestDTO) {
        log.info("Yeu cau nhap kho sku {} voi so luong {} boi keeper {}",
                inventoryRequestDTO.getSku(), inventoryRequestDTO.getQuantity(), inventoryRequestDTO.getKeeperId());

        WarehouseKeeper keeper = warehouseKeeperRepository.findById(inventoryRequestDTO.getKeeperId()).orElse(null);
        if (keeper == null) {
            log.warn("Khong tim thay nhan vien kho {} khi nhap kho", inventoryRequestDTO.getKeeperId());
            return new ResponseEntity<>("Khong tim thay nhan vien kho", HttpStatus.NOT_FOUND);
        }

        if (!productRepository.existsBySku(inventoryRequestDTO.getSku())) {
            log.warn("Khong tim thay hang hoa sku {} khi nhap kho", inventoryRequestDTO.getSku());
            return new ResponseEntity<>("Khong tim thay ma SKU", HttpStatus.NOT_FOUND);
        }

        int updatedRows = productRepository.increaseQuantityBySku(
                inventoryRequestDTO.getSku(), inventoryRequestDTO.getQuantity());
        if (updatedRows == 0) {
            log.warn("Nhap kho that bai do du lieu sku {} da thay doi", inventoryRequestDTO.getSku());
            return new ResponseEntity<>("Khong the cap nhat so luong hang hoa", HttpStatus.CONFLICT);
        }

        Product updatedProduct = productRepository.findBySku(inventoryRequestDTO.getSku()).orElse(null);
        log.info("Nhap kho thanh cong sku {} so luong {} boi keeper {}",
                inventoryRequestDTO.getSku(), inventoryRequestDTO.getQuantity(), keeper.getStaffCode());
        return new ResponseEntity<>(updatedProduct, HttpStatus.OK);
    }

    @Transactional
    public ResponseEntity<?> exportProduct(InventoryRequestDTO inventoryRequestDTO) {
        log.info("Yeu cau xuat kho sku {} voi so luong {} boi keeper {}",
                inventoryRequestDTO.getSku(), inventoryRequestDTO.getQuantity(), inventoryRequestDTO.getKeeperId());

        WarehouseKeeper keeper = warehouseKeeperRepository.findById(inventoryRequestDTO.getKeeperId()).orElse(null);
        if (keeper == null) {
            log.warn("Khong tim thay nhan vien kho {} khi xuat kho", inventoryRequestDTO.getKeeperId());
            return new ResponseEntity<>("Khong tim thay nhan vien kho", HttpStatus.NOT_FOUND);
        }

        Long currentQuantity = productRepository.findQuantityBySku(inventoryRequestDTO.getSku()).orElse(null);
        if (currentQuantity == null) {
            log.warn("Khong tim thay hang hoa sku {} khi xuat kho", inventoryRequestDTO.getSku());
            return new ResponseEntity<>("Khong tim thay ma SKU", HttpStatus.NOT_FOUND);
        }

        if (currentQuantity < inventoryRequestDTO.getQuantity()) {
            log.warn("Xuat kho that bai sku {}: ton kho {}, yeu cau {}",
                    inventoryRequestDTO.getSku(), currentQuantity, inventoryRequestDTO.getQuantity());
            throw new IllegalArgumentException("Số lượng xuất hàng vượt quá tồn kho hiện tại!");
        }

        int updatedRows = productRepository.decreaseQuantityBySkuIfEnough(
                inventoryRequestDTO.getSku(), inventoryRequestDTO.getQuantity());
        if (updatedRows == 0) {
            log.warn("Xuat kho that bai do ton kho sku {} da thay doi", inventoryRequestDTO.getSku());
            return new ResponseEntity<>("Ton kho da thay doi, vui long thu lai", HttpStatus.CONFLICT);
        }

        Product updatedProduct = productRepository.findBySku(inventoryRequestDTO.getSku()).orElse(null);
        log.info("Xuat kho thanh cong sku {} so luong {} boi keeper {}",
                inventoryRequestDTO.getSku(), inventoryRequestDTO.getQuantity(), keeper.getStaffCode());
        return new ResponseEntity<>(updatedProduct, HttpStatus.OK);
    }

    public ResponseEntity<?> getLowStockProducts() {
        log.info("Yeu cau kiem ke danh sach hang hoa co ton kho duoi {}", LOW_STOCK_LIMIT);
        List<Product> products = productRepository.findByQuantityLessThan(LOW_STOCK_LIMIT);
        log.info("Kiem ke hoan tat, phat hien {} hang hoa can nhap them", products.size());
        return new ResponseEntity<>(products, HttpStatus.OK);
    }
}
