package org.example.session10_baitap03.repository;

import org.example.session10_baitap03.model.entity.WarehouseKeeper;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface WarehouseKeeperRepository extends JpaRepository<WarehouseKeeper, Long> {
    Optional<WarehouseKeeper> findByStaffCode(String staffCode);
}