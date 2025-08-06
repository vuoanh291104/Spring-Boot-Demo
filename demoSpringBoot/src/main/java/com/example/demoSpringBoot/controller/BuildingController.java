package com.example.demoSpringBoot.controller;
import com.example.demoSpringBoot.entity.Building;
import com.example.demoSpringBoot.service.BuildingService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class BuildingController {
    @Autowired
    private BuildingService buildingService;
    @GetMapping("/buildings")
    public String getBuildings(Model model) {
        model.addAttribute("buildings", buildingService.getAllBuildings());
        model.addAttribute("building", new Building());
        return "buildings";
    }

    @PostMapping("/buildings")
    public String addBuilding(@ModelAttribute("building") @Valid Building building, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("buildings", buildingService.getAllBuildings());
            return "buildings";
        }
        buildingService.saveBuilding(building);
        return "redirect:/buildings";
    }

    @GetMapping("/buildings/edit/{id}")
    public String editBuildingForm(@PathVariable Long id, Model model) {
        Building building = buildingService.getBuildingById(id);
        if (building == null) {
            return "redirect:/buildings";
        }
        model.addAttribute("building", building);
        return "edit-building";
    }

    @PostMapping("/buildings/update/{id}")
    public String updateBuilding(@PathVariable Long id, @ModelAttribute("building") @Valid Building building, BindingResult result) {
        if (result.hasErrors()) {
            return "edit-building";
        }
        building.setId(id);
        buildingService.saveBuilding(building);
        return "redirect:/buildings";
    }

    @GetMapping("/buildings/delete/{id}")
    public String deleteBuilding(@PathVariable Long id) {
        buildingService.deletBuilding(id);
        return "redirect:/buildings";
    }
}
