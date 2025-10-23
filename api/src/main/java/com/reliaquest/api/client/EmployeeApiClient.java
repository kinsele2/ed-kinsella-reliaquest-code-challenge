package com.reliaquest.api.client;

import com.reliaquest.api.model.Employee;
import com.reliaquest.api.model.EmployeeInput;
import com.reliaquest.api.model.EmployeeResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;
import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class EmployeeApiClient {

    private final RestTemplate restTemplate;

    @Value("${api.employee.url}")
    private String baseEmployeeApiUrl;

    public EmployeeResponseDto<List<Employee>> fetchAllEmployees() {
        log.info("Requesting all employees from URL: {}", baseEmployeeApiUrl);

        try {
            ResponseEntity<EmployeeResponseDto<List<Employee>>> response = restTemplate.exchange(
                    baseEmployeeApiUrl,
                    HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<EmployeeResponseDto<List<Employee>>>() {
                    }
            );

            if (response.getStatusCode().is2xxSuccessful()) {
                log.info("Received successful response from the server");
                return response.getBody();
            } else {
                log.warn("Received a non-successful response from the server: {}", response.getStatusCode());
                return null;
            }
        } catch (RestClientException e) {
            log.error("Failed on requesting all employees from the server: {}", e.getMessage());
            throw e;
        }
    }

    public EmployeeResponseDto<Employee> fetchEmployeeByUUID(UUID id) {
        String url = UriComponentsBuilder
                .fromHttpUrl(baseEmployeeApiUrl)
                .path("/{id}")
                .buildAndExpand(id)
                .toUriString();

        log.info("Requesting employee by UUID using URL: {}", url);

        try {
            ResponseEntity<EmployeeResponseDto<Employee>> response = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<EmployeeResponseDto<Employee>>() {
                    }
            );

            if (response.getStatusCode().is2xxSuccessful()) {
                log.info("Received successful response from the server");
                return response.getBody();
            } else {
                log.warn("Received a non-successful response from the server: {}", response.getStatusCode());
                return null;
            }
        } catch (RestClientException e) {
            log.error("Failed on requesting employee by UUID from the server: {}", e.getMessage());
            throw e;
        }
    }

    public EmployeeResponseDto<Employee> createNewEmployee(EmployeeInput employeeInput) {

        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<EmployeeInput> requestEntity = new HttpEntity<>(employeeInput, headers);

            ResponseEntity<EmployeeResponseDto<Employee>> response = restTemplate.exchange(
                    baseEmployeeApiUrl,
                    HttpMethod.POST,
                    requestEntity,
                    new ParameterizedTypeReference<EmployeeResponseDto<Employee>>() {}
            );

            if (response.getStatusCode().is2xxSuccessful()) {
                log.info("Received successful response from the server");
                return response.getBody();
            } else {
                log.warn("Received a non-successful response from the server: {}", response.getStatusCode());
                return null;
            }

        } catch (RestClientException e) {
            log.error("Error creating new Employee", e);
            throw e;
        }
    }
}
