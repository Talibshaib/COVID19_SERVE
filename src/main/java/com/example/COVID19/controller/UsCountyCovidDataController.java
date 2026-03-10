package com.example.COVID19.controller;

import com.example.COVID19.entity.UsCountyCovidData;
import com.example.COVID19.service.UsCountyCovidDataService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/us-counties")
public class UsCountyCovidDataController {

    private final UsCountyCovidDataService service;

    public UsCountyCovidDataController(UsCountyCovidDataService service) {
        this.service = service;
    }

    @GetMapping
    public Page<UsCountyCovidData> getAll(@RequestParam(required = false) String state,
                                           @RequestParam(required = false) String county,
                                           @RequestParam(defaultValue = "0") int page,
                                           @RequestParam(defaultValue = "10") int size) {
        if (state != null) {
            return service.getByState(state, page, size);
        } else if (county != null) {
            return service.getByCounty(county, page, size);
        }
        return service.getAll(page, size);
    }

    @PutMapping("/{id}")
    public UsCountyCovidData update(@PathVariable Long id, @RequestBody UsCountyCovidData data) {
        UsCountyCovidData updated = service.update(id, data);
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
