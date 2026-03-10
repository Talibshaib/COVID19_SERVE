package com.example.COVID19.service;

import com.example.COVID19.entity.Covid19CleanComplete;
import com.example.COVID19.repository.Covid19CleanCompleteRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
public class Covid19CleanCompleteService {

    private final Covid19CleanCompleteRepository repository;

    public Covid19CleanCompleteService(Covid19CleanCompleteRepository repository) {
        this.repository = repository;
    }

    public Page<Covid19CleanComplete> getAll(int page, int size) {
        return repository.findAll(PageRequest.of(page, size));
    }

    public Page<Covid19CleanComplete> getByCountry(String country, int page, int size) {
        return repository.findByCountryRegion(country, PageRequest.of(page, size));
    }

    public Covid19CleanComplete getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Covid19CleanComplete update(Long id, Covid19CleanComplete data) {
        return repository.findById(id).map(existing -> {
            if (data.getCountryRegion() != null) existing.setCountryRegion(data.getCountryRegion());
            if (data.getConfirmed() != null) existing.setConfirmed(data.getConfirmed());
            if (data.getDeaths() != null) existing.setDeaths(data.getDeaths());
            if (data.getRecovered() != null) existing.setRecovered(data.getRecovered());
            return repository.save(existing);
        }).orElse(null);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
