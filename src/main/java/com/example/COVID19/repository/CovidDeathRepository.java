package com.example.COVID19.repository;

import com.example.COVID19.entity.CovidDeath;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CovidDeathRepository extends JpaRepository<CovidDeath, Long> {

    Page<CovidDeath> findByCountryIgnoreCase(String country, Pageable pageable);

    Page<CovidDeath> findByCountryIgnoreCaseAndYear(String country, Integer year, Pageable pageable);

    @Query("SELECT c.country, SUM(c.deaths) FROM CovidDeath c GROUP BY c.country")
    List<Object[]> getTotalDeathsByCountry();

    @Query("SELECT c.year, c.month, SUM(c.deaths) FROM CovidDeath c GROUP BY c.year, c.month ORDER BY c.year, c.month")
    List<Object[]> getGlobalMonthlyDeaths();
}
