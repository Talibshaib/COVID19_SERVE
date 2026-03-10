package com.example.COVID19.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "worldometer_data")
@Data
public class WorldometerData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "country_region")
    private String countryRegion;

    @Column(name = "total_cases")
    private Long totalCases;

    @Column(name = "new_cases")
    private Integer newCases;

    @Column(name = "total_deaths")
    private Long totalDeaths;

    @Column(name = "new_deaths")
    private Integer newDeaths;

    @Column(name = "total_recovered")
    private Long totalRecovered;

    @Column(name = "active_cases")
    private Long activeCases;

    @Column(name = "serious_critical")
    private Integer seriousCritical;

    @Column(name = "tot_cases_1m_pop")
    private Double totCases1mPop;

    private String continent;
    private Long population;
}
