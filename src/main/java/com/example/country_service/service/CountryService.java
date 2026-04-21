package com.example.country_service.service;

import com.example.country_service.client.CountryApiClient;
import com.example.country_service.mapper.CountryMapper;
import com.example.country_service.model.CountryResponse;
import com.example.country_service.exception.BadRequestException;
import org.springframework.stereotype.Service;

@Service
public class CountryService {

    private final CountryApiClient client;
    private final CountryMapper mapper;

    public CountryService(CountryApiClient client, CountryMapper mapper) {
        this.client = client;
        this.mapper = mapper;
    }

    public CountryResponse getCountry(String code) {

        if (code == null || code.length() != 2) {
            throw new BadRequestException("Invalid country code");
        }

        return mapper.toResponse(client.fetchCountry(code));
    }
}