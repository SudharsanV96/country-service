package com.example.country_service.integration;

import com.example.country_service.model.CountryResponse;
import com.example.country_service.service.CountryService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

@SpringBootTest
class CountryIntegrationTest {

    @Autowired
    private CountryService service;

    @Autowired
    private RestTemplate restTemplate;

    @Test
    void shouldMockExternalApiAndReturnResponse() {

        MockRestServiceServer server =
                MockRestServiceServer.createServer(restTemplate);

        String mockJson = "[{" +
        	    "\"cca2\":\"US\"," +
        	    "\"name\":{\"common\":\"United States\"}," +
        	    "\"capital\":[\"Washington, D.C.\"]," +
        	    "\"region\":\"Americas\"," +
        	    "\"population\":5000000" +
        	"}]";

        server.expect(requestTo("https://restcountries.com/v3.1/alpha/US"))
              .andRespond(withSuccess(mockJson, MediaType.APPLICATION_JSON));

        CountryResponse response = service.getCountry("US");

        assertEquals("MEDIUM", response.getSizeCategory());
    }
}
