package com.example.COVID19.controller;

import com.example.COVID19.entity.CountryWiseLatest;
import com.example.COVID19.service.CountryWiseLatestService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/latest")
public class CountryWiseLatestController {

    private final CountryWiseLatestService service;

    public CountryWiseLatestController(CountryWiseLatestService service) {
        this.service = service;
    }

    @GetMapping
    public Page<CountryWiseLatest> getAll(@RequestParam(required = false) String country,
                                           @RequestParam(defaultValue = "0") int page,
                                           @RequestParam(defaultValue = "10") int size) {
        if (country != null) {
            CountryWiseLatest data = service.getByCountry(country);
            if (data == null) {
                return Page.empty();
            }
            return service.getAll(page, size);
        }
        return service.getAll(page, size);
    }

    @GetMapping("/{country}")
    public CountryWiseLatest getByCountry(@PathVariable String country) {
        CountryWiseLatest data = service.getByCountry(country);
        if (data == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Country not found");
        }
        return data;
    }

    @PutMapping("/{id}")
    public CountryWiseLatest update(@PathVariable Long id, @RequestBody CountryWiseLatest data) {
        CountryWiseLatest updated = service.update(id, data);
        if (updated == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Record not found");
        }
        return updated;
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
