package com.example.COVID19.service;

import com.example.COVID19.entity.WorldometerData;
import com.example.COVID19.repository.WorldometerDataRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
public class WorldometerDataService {

    private final WorldometerDataRepository repository;

    public WorldometerDataService(WorldometerDataRepository repository) {
        this.repository = repository;
    }

    public Page<WorldometerData> getAll(int page, int size) {
        return repository.findAll(PageRequest.of(page, size));
    }

    public Page<WorldometerData> getByCountry(String country, int page, int size) {
        return repository.findByCountryRegionContainingIgnoreCase(country, PageRequest.of(page, size));
    }

    public WorldometerData getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public WorldometerData update(Long id, WorldometerData data) {
        return repository.findById(id).map(existing -> {
            if (data.getCountryRegion() != null) existing.setCountryRegion(data.getCountryRegion());
            if (data.getContinent() != null) existing.setContinent(data.getContinent());
            if (data.getTotalCases() != null) existing.setTotalCases(data.getTotalCases());
            if (data.getTotalDeaths() != null) existing.setTotalDeaths(data.getTotalDeaths());
            if (data.getActiveCases() != null) existing.setActiveCases(data.getActiveCases());
            return repository.save(existing);
        }).orElse(null);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
