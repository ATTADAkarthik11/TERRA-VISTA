
package com.terravista.terra_vista.location;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "lgd_district")
public class District {

    @Id
    private Integer districtCode;

    private String districtNameEnglish;

    private String districtNameLocal;
}
