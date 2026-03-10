package com.example.COVID19.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "covid_19_clean_complete")
@Data
public class Covid19CleanComplete {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "province_state")
    private String provinceState;

    @Column(name = "country_region")
    private String countryRegion;

    private Double lat;
    private Double lon;
    private LocalDate date;
    private Long confirmed;
    private Long deaths;
    private Long recovered;
    private Long active;

    @Column(name = "who_region")
    private String whoRegion;
}
