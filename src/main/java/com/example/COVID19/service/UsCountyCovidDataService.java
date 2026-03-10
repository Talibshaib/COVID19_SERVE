package com.example.COVID19.service;

import com.example.COVID19.entity.UsCountyCovidData;
import com.example.COVID19.repository.UsCountyCovidDataRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
public class UsCountyCovidDataService {

    private final UsCountyCovidDataRepository repository;

    public UsCountyCovidDataService(UsCountyCovidDataRepository repository) {
        this.repository = repository;
    }

    public Page<UsCountyCovidData> getAll(int page, int size) {
        return repository.findAll(PageRequest.of(page, size));
    }

    public Page<UsCountyCovidData> getByState(String state, int page, int size) {
        return repository.findByState(state, PageRequest.of(page, size));
    }

    public Page<UsCountyCovidData> getByCounty(String county, int page, int size) {
        return repository.findByCounty(county, PageRequest.of(page, size));
    }

    public UsCountyCovidData getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public UsCountyCovidData update(Long id, UsCountyCovidData data) {
        return repository.findById(id).map(existing -> {
            if (data.getCounty() != null) existing.setCounty(data.getCounty());
            if (data.getState() != null) existing.setState(data.getState());
            if (data.getCases() != null) existing.setCases(data.getCases());
            if (data.getDeaths() != null) existing.setDeaths(data.getDeaths());
            return repository.save(existing);
        }).orElse(null);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
