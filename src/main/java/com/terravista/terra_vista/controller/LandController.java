package com.terravista.terra_vista.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.terravista.terra_vista.entity.Land;
import com.terravista.terra_vista.service.LandService;

@RestController
public class LandController {

    private final LandService landService;

    public LandController(LandService landService) {
        this.landService = landService;
    }

    @GetMapping("/api/lands")
    public List<Land> getAllLands() {
        return landService.getAllLands();
    }
    
    @GetMapping("/api/lands/search")
    public Land searchLand(@RequestParam String surveyNumber) {
        return landService.getLandBySurveyNumber(surveyNumber);
    }
    

    
}