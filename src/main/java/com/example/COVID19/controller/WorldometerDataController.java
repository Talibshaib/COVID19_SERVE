package com.example.COVID19.controller;

import com.example.COVID19.entity.WorldometerData;
import com.example.COVID19.service.WorldometerDataService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/worldometer")
public class WorldometerDataController {

    private final WorldometerDataService service;

    public WorldometerDataController(WorldometerDataService service) {
        this.service = service;
    }

    @GetMapping
    public Page<WorldometerData> getAll(@RequestParam(required = false) String country,
                                         @RequestParam(defaultValue = "0") int page,
                                         @RequestParam(defaultValue = "10") int size) {
        if (country != null) {
            return service.getByCountry(country, page, size);
        }
        return service.getAll(page, size);
    }

    @PutMapping("/{id}")
    public WorldometerData update(@PathVariable Long id, @RequestBody WorldometerData data) {
        WorldometerData updated = service.update(id, data);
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
