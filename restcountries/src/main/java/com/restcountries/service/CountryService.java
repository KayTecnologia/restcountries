package com.restcountries.service;

import com.restcountries.entity.Country;
import com.restcountries.exception.ResourceNotFoundException;
import com.restcountries.repository.CountryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CountryService {

    private final CountryRepository repository;

    public Country create(Country country) {
        return repository.save(country);
    }

    public Page<Country> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Country findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Country not found"));
    }

    public Country update(Long id, Country country) {

        Country existing = findById(id);

        existing.setName(country.getName());
        existing.setCapital(country.getCapital());
        existing.setContinent(country.getContinent());
        existing.setPopulation(country.getPopulation());

        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public Page<Country> filterByContinent(String continent, Pageable pageable) {
        return repository.findByContinent(continent, pageable);
    }
}