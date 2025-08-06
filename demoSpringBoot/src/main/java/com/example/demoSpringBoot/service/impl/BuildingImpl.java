package com.example.demoSpringBoot.service.impl;
import com.example.demoSpringBoot.entity.Building;
import com.example.demoSpringBoot.repository.BuildingRepo;
import com.example.demoSpringBoot.service.BuildingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class BuildingImpl implements BuildingService {
    @Autowired
    private BuildingRepo buildingRepo;
    @Override
    public List<Building> getAllBuildings() {
        return buildingRepo.findAll();
    }

    @Override
    public Building getBuildingById(Long id) {
        return buildingRepo.findById(id).orElse(null);
    }

    @Override
    public void saveBuilding(Building building) {
        buildingRepo.save(building);
    }

    @Override
    public void deletBuilding(Long id) {
        buildingRepo.deleteById(id);
    }
}
