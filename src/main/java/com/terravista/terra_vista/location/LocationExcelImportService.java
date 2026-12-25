
package com.terravista.terra_vista.location;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.terravista.terra_vista.repository.DistrictRepository;
import com.terravista.terra_vista.repository.MandalRepository;
import com.terravista.terra_vista.repository.VillageRepository;

@Component
public class LocationExcelImportService implements CommandLineRunner {

    private final DistrictRepository districtRepository;
    private final MandalRepository mandalRepository;
    private final VillageRepository villageRepository;

    private final DataFormatter formatter = new DataFormatter();

    public LocationExcelImportService(
            DistrictRepository districtRepository,
            MandalRepository mandalRepository,
            VillageRepository villageRepository) {

        this.districtRepository = districtRepository;
        this.mandalRepository = mandalRepository;
        this.villageRepository = villageRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        importDistricts();
        importMandals();
        importVillages();
    }

    private void importDistricts() throws Exception {

        if (districtRepository.count() > 0) {
            System.out.println("District data already exists.");
            return;
        }

        List<District> districts = new ArrayList<>();

        try (InputStream input = getClass().getClassLoader()
                .getResourceAsStream("location-data/District.xlsx")) {

            if (input == null) {
                throw new RuntimeException("District.xlsx not found!");
            }

            try (Workbook workbook = WorkbookFactory.create(input)) {

                var sheet = workbook.getSheetAt(0);

                for (Row row : sheet) {

                    Integer code = getInteger(row, 1);

                    if (code == null) continue;

                    District district = new District();
                    district.setDistrictCode(code);
                    district.setDistrictNameEnglish(getText(row, 3));
                    district.setDistrictNameLocal(getText(row, 4));

                    districts.add(district);
                }
            }
        }

        districtRepository.saveAll(districts);
        System.out.println("Districts imported: " + districts.size());
    }

    private void importMandals() throws Exception {

        if (mandalRepository.count() > 0) {
            System.out.println("Mandal data already exists.");
            return;
        }

        List<Mandal> mandals = new ArrayList<>();

        try (InputStream input = getClass().getClassLoader()
                .getResourceAsStream("location-data/Mandal.xlsx")) {

            if (input == null) {
                throw new RuntimeException("Mandal.xlsx not found!");
            }

            try (Workbook workbook = WorkbookFactory.create(input)) {

                var sheet = workbook.getSheetAt(0);

                for (Row row : sheet) {

                    Integer code = getInteger(row, 3);

                    if (code == null) continue;

                    Mandal mandal = new Mandal();
                    mandal.setDistrictCode(getInteger(row, 1));
                    mandal.setDistrictNameEnglish(getText(row, 2));
                    mandal.setSubdistrictCode(code);
                    mandal.setSubdistrictNameEnglish(getText(row, 5));
                    mandal.setSubdistrictNameLocal(getText(row, 6));

                    mandals.add(mandal);
                }
            }
        }

        mandalRepository.saveAll(mandals);
        System.out.println("Mandals imported: " + mandals.size());
    }

    private void importVillages() throws Exception {

        if (villageRepository.count() > 0) {
            System.out.println("Village data already exists.");
            return;
        }

        List<Village> villages = new ArrayList<>();

        try (InputStream input = getClass().getClassLoader()
                .getResourceAsStream("location-data/Village.xlsx")) {

            if (input == null) {
                throw new RuntimeException("Village.xlsx not found!");
            }

            try (Workbook workbook = WorkbookFactory.create(input)) {

                var sheet = workbook.getSheetAt(0);

                for (Row row : sheet) {

                    Integer code = getInteger(row, 5);

                    if (code == null) continue;

                    Village village = new Village();
                    village.setDistrictCode(getInteger(row, 1));
                    village.setDistrictNameEnglish(getText(row, 2));
                    village.setSubdistrictCode(getInteger(row, 3));
                    village.setSubdistrictNameEnglish(getText(row, 4));
                    village.setVillageCode(code);
                    village.setVillageVersion(getInteger(row, 6));
                    village.setVillageNameEnglish(getText(row, 7));
                    village.setVillageNameLocal(getText(row, 8));
                    village.setVillageStatus(getText(row, 9));
                    village.setCensus2001Code(getText(row, 10));
                    village.setCensus2011Code(getText(row, 11));

                    villages.add(village);
                }
            }
        }

        villageRepository.saveAll(villages);
        System.out.println("Villages imported: " + villages.size());
    }

    private String getText(Row row, int column) {

        if (row == null || row.getCell(column) == null) {
            return "";
        }

        return formatter.formatCellValue(row.getCell(column)).trim();
    }

    private Integer getInteger(Row row, int column) {

        String value = getText(row, column);

        if (value.isEmpty()) return null;

        try {
            return (int) Double.parseDouble(value);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
