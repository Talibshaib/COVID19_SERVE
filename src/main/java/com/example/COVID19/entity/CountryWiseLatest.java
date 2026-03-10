package com.example.COVID19.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "country_wise_latest")
@Data
public class CountryWiseLatest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "country_region")
    private String countryRegion;

    private Long confirmed;
    private Long deaths;
    private Long recovered;
    private Long active;

    @Column(name = "new_cases")
    private Long newCases;

    @Column(name = "new_deaths")
    private Long newDeaths;

    @Column(name = "new_recovered")
    private Long newRecovered;

    @Column(name = "who_region")
    private String whoRegion;
}
