package com.example.COVID19.repository;

import com.example.COVID19.entity.Covid19CleanComplete;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Covid19CleanCompleteRepository extends JpaRepository<Covid19CleanComplete, Long> {
    Page<Covid19CleanComplete> findByCountryRegion(String countryRegion, Pageable pageable);
}
