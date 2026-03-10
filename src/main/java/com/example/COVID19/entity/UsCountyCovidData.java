package com.example.COVID19.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "us_county_covid_data")
@Data
public class UsCountyCovidData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;
    private String county;
    private String state;
    private Integer fips;
    private Integer cases;
    private Integer deaths;
}
