package com.example.COVID19.controller;

import com.example.COVID19.entity.CovidDeath;
import com.example.COVID19.service.CovidDeathService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/deaths")
public class CovidDeathController {

    private final CovidDeathService covidDeathService;

    public CovidDeathController(CovidDeathService covidDeathService) {
        this.covidDeathService = covidDeathService;
    }

    @GetMapping
    public Page<CovidDeath> getAll(@RequestParam(required = false) String country,
                                   @RequestParam(required = false) Integer year,
                                   @RequestParam(defaultValue = "0") int page,
                                   @RequestParam(defaultValue = "10") int size) {
        if (country != null && year != null) {
            return covidDeathService.getByCountryAndYear(country, year, page, size);
        } else if (country != null) {
            return covidDeathService.getByCountry(country, page, size);
        }
        return covidDeathService.getAll(page, size);
    }

    @GetMapping("/{id}")
    public CovidDeath getById(@PathVariable Long id) {
        CovidDeath covidDeath = covidDeathService.getById(id);
        if (covidDeath == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Record not found");
        }
        return covidDeath;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CovidDeath create(@RequestBody CovidDeath covidDeath) {
        return covidDeathService.create(covidDeath);
    }

    @PutMapping("/{id}")
    public CovidDeath update(@PathVariable Long id, @RequestBody CovidDeath covidDeath) {
        CovidDeath updated = covidDeathService.update(id, covidDeath);
        if (updated == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Record not found");
        }
        return updated;
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        covidDeathService.delete(id);
    }
}
