
package com.terravista.terra_vista.config;

import java.util.ArrayList;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.terravista.terra_vista.entity.Land;
import com.terravista.terra_vista.location.Village;
import com.terravista.terra_vista.repository.LandRepository;
import com.terravista.terra_vista.repository.VillageRepository;

@Component
public class DataLoader implements CommandLineRunner {

    private final LandRepository landRepository;
    private final VillageRepository villageRepository;

    private final String[] owners = {
        "Ravi Kumar", "Suresh Rao", "Arjun Kumar",
        "Venkat Rao", "Ramesh Naidu", "Lakshmi Devi",
        "Srinivas", "Prasad Kumar", "Mohan Rao",
        "Krishna Reddy"
    };

    private final String[] landTypes = {
        "Agricultural", "Residential", "Commercial",
        "Agricultural", "Residential"
    };

    public DataLoader(
            LandRepository landRepository,
            VillageRepository villageRepository) {

        this.landRepository = landRepository;
        this.villageRepository = villageRepository;
    }

    @Override
    public void run(String... args) {

        // Remove previous demo records before generating new records.
        landRepository.deleteAll();

        List<Village> villages = villageRepository.findAll();

        List<Land> lands = new ArrayList<>();

        for (Village village : villages) {

            for (int i = 1; i <= 5; i++) {

                Land land = new Land();

                land.setSurveyNumber(
                    village.getVillageCode() + "/" + i
                );

                land.setVillage(village.getVillageNameEnglish());
                land.setMandal(village.getSubdistrictNameEnglish());
                land.setDistrict(village.getDistrictNameEnglish());

                land.setOwnerName(
                    owners[(village.getVillageCode() + i) % owners.length]
                );

                land.setLandType(landTypes[i - 1]);

                double area = 0.5 +
                    ((village.getVillageCode() + i * 13) % 475) / 100.0;

                land.setAreaInAcres(area);

                double rate = 500000 +
                    ((village.getVillageCode() % 10) * 100000);

                land.setEstimatedValue(area * rate);

                lands.add(land);
            }
        }

        landRepository.saveAll(lands);

        System.out.println("-----------------------------------");
        System.out.println("TERRA VISTA DEMO DATA GENERATED");
        System.out.println("Total Villages: " + villages.size());
        System.out.println("Total Land Records: " + lands.size());
        System.out.println("-----------------------------------");
    }
}
