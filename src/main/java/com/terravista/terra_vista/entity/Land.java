package com.terravista.terra_vista.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity

public class Land {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String surveyNumber;
    private String village;
    private String mandal;
    private String district;
    private String landType;
    private double areaInAcres;
    private String ownerName;
    private double estimatedValue;
}