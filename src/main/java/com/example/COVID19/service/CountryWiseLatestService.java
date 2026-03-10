package com.example.COVID19.service;

import com.example.COVID19.entity.CountryWiseLatest;
import com.example.COVID19.repository.CountryWiseLatestRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
public class CountryWiseLatestService {

    private final CountryWiseLatestRepository repository;

    public CountryWiseLatestService(CountryWiseLatestRepository repository) {
        this.repository = repository;
    }

    public Page<CountryWiseLatest> getAll(int page, int size) {
        return repository.findAll(PageRequest.of(page, size));
    }

    public CountryWiseLatest getByCountry(String country) {
        return repository.findByCountryRegion(country).orElse(null);
    }

    public CountryWiseLatest getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public CountryWiseLatest update(Long id, CountryWiseLatest data) {
        return repository.findById(id).map(existing -> {
            if (data.getCountryRegion() != null) existing.setCountryRegion(data.getCountryRegion());
            if (data.getConfirmed() != null) existing.setConfirmed(data.getConfirmed());
            if (data.getDeaths() != null) existing.setDeaths(data.getDeaths());
            if (data.getRecovered() != null) existing.setRecovered(data.getRecovered());
            if (data.getActive() != null) existing.setActive(data.getActive());
            return repository.save(existing);
        }).orElse(null);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
