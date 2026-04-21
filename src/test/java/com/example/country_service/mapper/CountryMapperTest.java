package com.example.country_service.mapper;

import com.example.country_service.model.ExternalCountryResponse;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Map;

class CountryMapperTest {

    private final CountryMapper mapper = new CountryMapper();

    @Test
    void shouldReturnLargeCategory() {

        ExternalCountryResponse ext = new ExternalCountryResponse();

        ExternalCountryResponse.Name name = new ExternalCountryResponse.Name();
        name.setCommon("Test Country");

        ext.setName(name);
        ext.setCapital(List.of("Test City"));
        ext.setRegion("Test Region");
        ext.setCurrencies(Map.of("USD", new Object()));
        ext.setLanguages(Map.of("en", "English"));
        ext.setBorders(List.of("IND"));
        ext.setPopulation(20_000_000);
        ext.setCca2("TC");

        String result = mapper.toResponse(ext).getSizeCategory();

        assertEquals("LARGE", result);
    }
}