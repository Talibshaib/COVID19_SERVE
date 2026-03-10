package com.example.COVID19.controller;

import com.example.COVID19.entity.Covid19CleanComplete;
import com.example.COVID19.service.Covid19CleanCompleteService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/trends")
public class Covid19CleanCompleteController {

    private final Covid19CleanCompleteService service;

    public Covid19CleanCompleteController(Covid19CleanCompleteService service) {
        this.service = service;
    }

    @GetMapping
    public Page<Covid19CleanComplete> getAll(@RequestParam(required = false) String country,
                                              @RequestParam(defaultValue = "0") int page,
                                              @RequestParam(defaultValue = "10") int size) {
        if (country != null) {
            return service.getByCountry(country, page, size);
        }
        return service.getAll(page, size);
    }

    @PutMapping("/{id}")
    public Covid19CleanComplete update(@PathVariable Long id, @RequestBody Covid19CleanComplete data) {
        Covid19CleanComplete updated = service.update(id, data);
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
