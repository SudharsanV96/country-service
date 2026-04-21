package com.example.country_service.mapper;

import com.example.country_service.model.CountryResponse;
import com.example.country_service.model.ExternalCountryResponse;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CountryMapper {

    public CountryResponse toResponse(ExternalCountryResponse ext) {

        CountryResponse res = new CountryResponse();

        res.setCountryCode(ext.getCca2());
        res.setName(
        	    ext.getName() != null ? ext.getName().getCommon() : null
        	);
      
        res.setCapital(
        	    ext.getCapital() != null && !ext.getCapital().isEmpty()
        	        ? ext.getCapital().get(0)
        	        : null
        	);
     
        res.setRegion(ext.getRegion());
        
        res.setCurrencies(
        	    ext.getCurrencies() != null
        	        ? ext.getCurrencies().keySet().stream().toList()
        	        : List.of()
        	);

        	res.setLanguages(
        	    ext.getLanguages() != null
        	        ? new ArrayList<>(ext.getLanguages().values())
        	        : List.of()
        	);

        	res.setBorders(
        	    ext.getBorders() != null ? ext.getBorders() : List.of()
        	);
        
        
        res.setBorders(
        	    ext.getBorders() != null ? ext.getBorders() : List.of()
        	);

        res.setSizeCategory(getSize(ext.getPopulation()));

        return res;
    }

    private String getSize(long population) {
        if (population < 1_000_000) return "SMALL";
        if (population <= 10_000_000) return "MEDIUM";
        return "LARGE";
    }
}