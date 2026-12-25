
package com.terravista.terra_vista.location;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "lgd_mandal")
public class Mandal {

    @Id
    private Integer subdistrictCode;

    private Integer districtCode;

    private String districtNameEnglish;

    private String subdistrictNameEnglish;

    private String subdistrictNameLocal;
}
