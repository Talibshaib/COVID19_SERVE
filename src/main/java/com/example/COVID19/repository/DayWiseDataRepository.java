package com.example.COVID19.repository;

import com.example.COVID19.entity.DayWiseData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DayWiseDataRepository extends JpaRepository<DayWiseData, Long> {
}
