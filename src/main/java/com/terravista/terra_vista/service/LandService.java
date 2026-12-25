package com.terravista.terra_vista.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.terravista.terra_vista.entity.Land;
import com.terravista.terra_vista.repository.LandRepository;

@Service
public class LandService {

    private final LandRepository landRepository;

    public LandService(LandRepository landRepository) {
        this.landRepository = landRepository;
    }

    public List<Land> getAllLands() {
        return landRepository.findAll();
    }

    public Land saveLand(Land land) {
        return landRepository.save(land);
    }
    
    public Land getLandBySurveyNumber(String surveyNumber) {
        return landRepository.findBySurveyNumber(surveyNumber);
    }
    
}