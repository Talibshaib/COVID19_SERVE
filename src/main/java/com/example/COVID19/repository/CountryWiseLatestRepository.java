package com.example.COVID19.repository;

import com.example.COVID19.entity.CountryWiseLatest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface CountryWiseLatestRepository extends JpaRepository<CountryWiseLatest, Long> {
    Optional<CountryWiseLatest> findByCountryRegion(String countryRegion);
}
