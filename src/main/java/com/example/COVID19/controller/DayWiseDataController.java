package com.example.COVID19.controller;

import com.example.COVID19.entity.DayWiseData;
import com.example.COVID19.service.DayWiseDataService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/daywise")
public class DayWiseDataController {

    private final DayWiseDataService service;

    public DayWiseDataController(DayWiseDataService service) {
        this.service = service;
    }

    @GetMapping
    public Page<DayWiseData> getAll(@RequestParam(defaultValue = "0") int page,
                                     @RequestParam(defaultValue = "10") int size) {
        return service.getAll(page, size);
    }

    @PutMapping("/{id}")
    public DayWiseData update(@PathVariable Long id, @RequestBody DayWiseData data) {
        DayWiseData updated = service.update(id, data);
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
