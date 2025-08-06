package com.example.demoSpringBoot.service;

import com.example.demoSpringBoot.entity.Building;

import java.util.List;

public interface BuildingService {
    List<Building> getAllBuildings();
    Building getBuildingById(Long id);
    void saveBuilding(Building building);
    void deletBuilding(Long id);

}
