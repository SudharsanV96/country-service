package com.example.country_service.client;

import com.example.country_service.exception.ExternalServiceException;
import com.example.country_service.exception.NotFoundException;
import com.example.country_service.model.ExternalCountryResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.*;

@Component
public class CountryApiClient {

    private final RestTemplate restTemplate;

    public CountryApiClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public ExternalCountryResponse fetchCountry(String code) {

        try {
            String url = "https://restcountries.com/v3.1/alpha/" + code;

            ResponseEntity<ExternalCountryResponse[]> response =
                    restTemplate.getForEntity(url, ExternalCountryResponse[].class);

            if (response.getBody() == null || response.getBody().length == 0) {
                throw new NotFoundException("Country not found");
            }

            return response.getBody()[0];

        } catch (HttpClientErrorException.NotFound e) {
            throw new NotFoundException("Country not found");
        } catch (Exception e) {
            throw new ExternalServiceException("External API error");
        }
    }
}