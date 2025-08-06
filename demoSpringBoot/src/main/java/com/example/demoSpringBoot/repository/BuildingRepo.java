package com.example.demoSpringBoot.repository;

import com.example.demoSpringBoot.entity.Building;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BuildingRepo extends JpaRepository<Building, Long> {
}
