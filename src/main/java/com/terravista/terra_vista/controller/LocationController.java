
package com.terravista.terra_vista.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.terravista.terra_vista.location.District;
import com.terravista.terra_vista.location.Mandal;
import com.terravista.terra_vista.location.Village;
import com.terravista.terra_vista.repository.DistrictRepository;
import com.terravista.terra_vista.repository.MandalRepository;
import com.terravista.terra_vista.repository.VillageRepository;

@RestController
public class LocationController {

    private final DistrictRepository districtRepository;
    private final MandalRepository mandalRepository;
    private final VillageRepository villageRepository;

    public LocationController(
            DistrictRepository districtRepository,
            MandalRepository mandalRepository,
            VillageRepository villageRepository) {

        this.districtRepository = districtRepository;
        this.mandalRepository = mandalRepository;
        this.villageRepository = villageRepository;
    }

    @GetMapping("/api/locations/districts")
    public List<District> getDistricts() {
        return districtRepository.findAll();
    }

    @GetMapping("/api/locations/mandals")
    public List<Mandal> getMandals(@RequestParam Integer districtCode) {
        return mandalRepository.findByDistrictCode(districtCode);
    }

    @GetMapping("/api/locations/villages")
    public List<Village> getVillages(@RequestParam Integer subdistrictCode) {
        return villageRepository.findBySubdistrictCode(subdistrictCode);
    }
}
