package com.example.COVID19.repository;

import com.example.COVID19.entity.UsCountyCovidData;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsCountyCovidDataRepository extends JpaRepository<UsCountyCovidData, Long> {
    Page<UsCountyCovidData> findByState(String state, Pageable pageable);
    Page<UsCountyCovidData> findByCounty(String county, Pageable pageable);
}
