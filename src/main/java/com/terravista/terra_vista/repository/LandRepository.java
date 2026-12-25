package com.terravista.terra_vista.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.terravista.terra_vista.entity.Land;

public interface LandRepository extends JpaRepository<Land, Long> {
	
	Land findBySurveyNumber(String surveyNumber);
	
}