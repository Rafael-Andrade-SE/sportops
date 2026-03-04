package com.sportops.equipment.repository;

import com.sportops.equipment.domain.Equipment;
import com.sportops.equipment.domain.EquipmentCondition;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface EquipmentRepository extends JpaRepository<Equipment, UUID> {

    boolean existsByNameAndCategory(String name, String category);

    Page<Equipment> findByActiveTrue(Pageable pageable);

    List<Equipment> findByCategory(String category);

    List<Equipment> findByCondition(EquipmentCondition condition);
}