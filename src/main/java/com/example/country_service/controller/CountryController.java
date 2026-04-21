package com.example.country_service.controller;

import com.example.country_service.model.CountryResponse;
import com.example.country_service.service.CountryService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/countries")
public class CountryController {

    private final CountryService service;

    public CountryController(CountryService service) {
        this.service = service;
    }

    @GetMapping("/{code}")
    public CountryResponse getCountry(@PathVariable String code) {
        return service.getCountry(code);
    }
}