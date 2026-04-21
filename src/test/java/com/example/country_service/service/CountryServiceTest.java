package com.example.country_service.service;

import com.example.country_service.client.CountryApiClient;
import com.example.country_service.exception.BadRequestException;
import com.example.country_service.mapper.CountryMapper;
import com.example.country_service.model.CountryResponse;
import com.example.country_service.model.ExternalCountryResponse;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CountryServiceTest {

    @Mock
    private CountryApiClient client;

    @Mock
    private CountryMapper mapper;

    @InjectMocks
    private CountryService service;

    @Test
    void shouldThrowBadRequestForInvalidCode() {
        assertThrows(BadRequestException.class,
                () -> service.getCountry("USA"));
    }

    @Test
    void shouldReturnMappedResponse() {

        ExternalCountryResponse ext = new ExternalCountryResponse();
        CountryResponse response = new CountryResponse();

        when(client.fetchCountry("US")).thenReturn(ext);
        when(mapper.toResponse(ext)).thenReturn(response);

        CountryResponse result = service.getCountry("US");

        assertNotNull(result);
        verify(client).fetchCountry("US");
        verify(mapper).toResponse(ext);
    }
}