
package com.terravista.terra_vista.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.terravista.terra_vista.location.Mandal;

public interface MandalRepository extends JpaRepository<Mandal, Integer> {

    List<Mandal> findByDistrictCode(Integer districtCode);

}
