package com.tmdt.m3s12.repository;

import com.tmdt.m3s12.model.Supply;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SupplyRepository extends JpaRepository<Supply, Long> {
    Optional<Supply> findByIdAndIsDeletedFalse(Long id);
}
