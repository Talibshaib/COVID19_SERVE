package com.example.COVID19.service;

import com.example.COVID19.entity.CovidDeath;
import com.example.COVID19.repository.CovidDeathRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CovidDeathService {

    private final CovidDeathRepository covidDeathRepository;

    public CovidDeathService(CovidDeathRepository covidDeathRepository) {
        this.covidDeathRepository = covidDeathRepository;
    }

    public Page<CovidDeath> getAll(int page, int size) {
        return covidDeathRepository.findAll(PageRequest.of(page, size));
    }

    public CovidDeath getById(Long id) {
        return covidDeathRepository.findById(id).orElse(null);
    }

    public Page<CovidDeath> getByCountry(String country, int page, int size) {
        return covidDeathRepository.findByCountryIgnoreCase(country, PageRequest.of(page, size));
    }

    public Page<CovidDeath> getByCountryAndYear(String country, Integer year, int page, int size) {
        return covidDeathRepository.findByCountryIgnoreCaseAndYear(country, year, PageRequest.of(page, size));
    }

    public CovidDeath create(CovidDeath covidDeath) {
        return covidDeathRepository.save(covidDeath);
    }

    public CovidDeath update(Long id, CovidDeath covidDeath) {
        return covidDeathRepository.findById(id)
                .map(existing -> {
                    existing.setCountry(covidDeath.getCountry());
                    existing.setCountryCode(covidDeath.getCountryCode());
                    existing.setWhoRegion(covidDeath.getWhoRegion());
                    existing.setWbIncome(covidDeath.getWbIncome());
                    existing.setYear(covidDeath.getYear());
                    existing.setMonth(covidDeath.getMonth());
                    existing.setAgegroup(covidDeath.getAgegroup());
                    existing.setDeaths(covidDeath.getDeaths());
                    return covidDeathRepository.save(existing);
                })
                .orElse(null);
    }

    public void delete(Long id) {
        covidDeathRepository.deleteById(id);
    }

    public List<Object[]> getTotalDeathsByCountry() {
        return covidDeathRepository.getTotalDeathsByCountry();
    }

    public List<Object[]> getGlobalMonthlyDeaths() {
        return covidDeathRepository.getGlobalMonthlyDeaths();
    }
}
