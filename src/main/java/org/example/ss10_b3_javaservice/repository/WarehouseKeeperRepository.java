package org.example.ss10_b3_javaservice.repository;

import org.example.ss10_b3_javaservice.model.entity.WarehouseKeeper;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WarehouseKeeperRepository extends JpaRepository<WarehouseKeeper, Long> {
    boolean existsByStaffCode(String staffCode);
}
