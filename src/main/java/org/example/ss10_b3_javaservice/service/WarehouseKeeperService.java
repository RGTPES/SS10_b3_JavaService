package org.example.ss10_b3_javaservice.service;

import jakarta.persistence.LockTimeoutException;
import lombok.extern.slf4j.Slf4j;
import org.example.ss10_b3_javaservice.model.dto.WarehouseKeeperCreateDTO;
import org.example.ss10_b3_javaservice.model.entity.WarehouseKeeper;
import org.example.ss10_b3_javaservice.repository.WarehouseKeeperRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class WarehouseKeeperService {
    @Autowired
    private WarehouseKeeperRepository warehouseKeeperRepository;

    public ResponseEntity<?> createKeeper(WarehouseKeeperCreateDTO warehouseKeeperCreateDTO) {
        log.info("Yeu cau tao nhan vien kho moi voi ma nhan vien {}",
                warehouseKeeperCreateDTO.getStaffCode());
        try {
            if (warehouseKeeperRepository.existsByStaffCode(warehouseKeeperCreateDTO.getStaffCode())) {
                log.warn("Nhan vien kho voi ma {} da ton tai", warehouseKeeperCreateDTO.getStaffCode());
                return new ResponseEntity<>("Ma nhan vien kho da ton tai", HttpStatus.CONFLICT);
            }

            WarehouseKeeper warehouseKeeper = new WarehouseKeeper();
            warehouseKeeper.setFullName(warehouseKeeperCreateDTO.getFullName());
            warehouseKeeper.setStaffCode(warehouseKeeperCreateDTO.getStaffCode());

            WarehouseKeeper savedKeeper = warehouseKeeperRepository.save(warehouseKeeper);
            log.info("Tao nhan vien kho thanh cong voi id {} va ma {}",
                    savedKeeper.getId(), savedKeeper.getStaffCode());
            return new ResponseEntity<>(savedKeeper, HttpStatus.CREATED);
        } catch (DataAccessException | LockTimeoutException e) {
            log.error("Loi database khi tao nhan vien kho {}", warehouseKeeperCreateDTO.getStaffCode(), e);
            return new ResponseEntity<>("Loi database: " + e.getMessage(), HttpStatus.SERVICE_UNAVAILABLE);
        } catch (Exception e) {
            log.error("Loi he thong khi tao nhan vien kho {}", warehouseKeeperCreateDTO.getStaffCode(), e);
            return new ResponseEntity<>("Loi he thong: " + e.getMessage(), HttpStatus.SERVICE_UNAVAILABLE);
        }
    }
}
