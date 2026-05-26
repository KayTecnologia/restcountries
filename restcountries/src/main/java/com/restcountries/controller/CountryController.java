package com.restcountries.controller;

import com.restcountries.entity.Country;
import com.restcountries.service.CountryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/countries")
@RequiredArgsConstructor
public class CountryController {

    private final CountryService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Country create(@RequestBody @Valid Country country) {
        return service.create(country);
    }

    @GetMapping
    public Page<Country> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        return service.findAll(PageRequest.of(page, size));
    }

    @GetMapping("/{id}")
    public Country findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public Country update(
            @PathVariable Long id,
            @RequestBody Country country
    ) {
        return service.update(id, country);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping("/filter")
    public Page<Country> filterByContinent(
            @RequestParam String continent,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        return service.filterByContinent(
                continent,
                PageRequest.of(page, size)
        );
    }
}