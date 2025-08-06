package com.example.demoApiRestful.service.impl;

import com.example.demoApiRestful.entity.Building;
import com.example.demoApiRestful.repository.BuildingRepo;
import com.example.demoApiRestful.service.BuildingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class BuildingImpl implements BuildingService {
    @Autowired
    private BuildingRepo buildingRepo;
    @Override
    public List<Building> getAllBuilding() {
        return buildingRepo.findAll();
    }

    @Override
    public Building getBuildingById(Long id) {
        return buildingRepo.findById(id).orElseThrow(()-> new RuntimeException("Building not found"));
    }

    @Override
    public void createBuilding(Building building) {
        buildingRepo.save(building);
    }

    @Override
    public void updateBuilding(Long id, Building buildingDetails) {
        Building building1 = getBuildingById(id);
        building1.setName(buildingDetails.getName());
        building1.setStreet(buildingDetails.getStreet());
        building1.setDistrict(buildingDetails.getDistrict());
        building1.setCity(buildingDetails.getCity());
        buildingRepo.save(building1);
    }

    @Override
    public void deleteBuilding(Long id) {
        buildingRepo.deleteById(id);
    }
}
