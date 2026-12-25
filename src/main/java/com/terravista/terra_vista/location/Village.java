
package com.terravista.terra_vista.location;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "lgd_village")
public class Village {

    @Id
    private Integer villageCode;

    private Integer districtCode;

    private String districtNameEnglish;

    private Integer subdistrictCode;

    private String subdistrictNameEnglish;

    private String villageNameEnglish;

    private String villageNameLocal;

    private Integer villageVersion;

    private String villageStatus;

    private String census2001Code;

    private String census2011Code;
}
