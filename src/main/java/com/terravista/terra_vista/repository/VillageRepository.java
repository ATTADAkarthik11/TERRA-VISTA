
package com.terravista.terra_vista.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.terravista.terra_vista.location.Village;

public interface VillageRepository extends JpaRepository<Village, Integer> {

    List<Village> findBySubdistrictCode(Integer subdistrictCode);

}
