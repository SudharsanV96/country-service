package com.example.country_service.model;

import lombok.Data;
import java.util.List;

@Data
public class CountryResponse {

    private String countryCode;
    private String name;
    private String capital;
    private String region;
    private List<String> currencies;
    private List<String> languages;
    private List<String> borders;
    private String sizeCategory;
}