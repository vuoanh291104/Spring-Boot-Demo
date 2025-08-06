package com.example.demoApiRestful.service;

import com.example.demoApiRestful.entity.Building;

import java.util.List;

public interface BuildingService {
    List<Building> getAllBuilding();
    Building getBuildingById(Long id);
    void createBuilding(Building building);
    void updateBuilding(Long id, Building buildingDetails);
    void deleteBuilding(Long id);
}
