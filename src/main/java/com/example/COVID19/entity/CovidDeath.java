package com.example.COVID19.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "covid_deaths")
@Data
public class CovidDeath {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100)
    private String country;

    @Column(name = "country_code", length = 3)
    private String countryCode;

    @Column(name = "who_region", length = 10)
    private String whoRegion;

    @Column(name = "wb_income", length = 20)
    private String wbIncome;

    private Integer year;

    private Integer month;

    @Column(length = 10)
    private String agegroup;

    @Column(nullable = true)
    private Integer deaths;

}
