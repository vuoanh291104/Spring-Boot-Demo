package com.example.demoApiRestful.controller;

import com.example.demoApiRestful.entity.Building;
import com.example.demoApiRestful.service.BuildingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/buildings")
public class BuildingController {
    @Autowired
    private BuildingService buildingService;

    @GetMapping
    public List<Building> getAllBuilding(){
        return buildingService.getAllBuilding();
    }
    @GetMapping("/{id}")
    public Building getBuildingById(@PathVariable Long id){
        return buildingService.getBuildingById(id);
    }

    @PostMapping
    public ResponseEntity<String> createNewBuilding(@RequestBody Building building){
        buildingService.createBuilding(building);
        return ResponseEntity.status(HttpStatus.CREATED).body("Building created successfully");
    }
    @PutMapping("/{id}")
    public ResponseEntity<String> updateBuildingInfo(@PathVariable Long id, @RequestBody Building building){
        buildingService.updateBuilding(id,building);
        return ResponseEntity.ok("Building updated successfully");
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBuilding(@PathVariable Long id){
        buildingService.deleteBuilding(id);
        return ResponseEntity.noContent().build();
    }

}
