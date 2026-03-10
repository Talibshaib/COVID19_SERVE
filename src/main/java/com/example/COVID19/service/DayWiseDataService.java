package com.example.COVID19.service;

import com.example.COVID19.entity.DayWiseData;
import com.example.COVID19.repository.DayWiseDataRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
public class DayWiseDataService {

    private final DayWiseDataRepository repository;

    public DayWiseDataService(DayWiseDataRepository repository) {
        this.repository = repository;
    }

    public Page<DayWiseData> getAll(int page, int size) {
        return repository.findAll(PageRequest.of(page, size));
    }

    public DayWiseData getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public DayWiseData update(Long id, DayWiseData data) {
        return repository.findById(id).map(existing -> {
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
