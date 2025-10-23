package com.reliaquest.api.controller;

import com.reliaquest.api.model.Employee;
import com.reliaquest.api.model.EmployeeInput;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@SpringBootTest
@ActiveProfiles("test")
public class EmployeeControllerTest {

    @Autowired
    private EmployeeController employeeController;

    @Test
    void testGetAllEmployeesIntegration() {
        ResponseEntity<List<Employee>> response = employeeController.getAllEmployees();

        // Validate the controller method gives a non-null response
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();


    }

    @Test
    void testGetEmployeeById() {
        ResponseEntity<Employee> response = employeeController.getEmployeeById("68997a73-00bb-451d-ae42-3a5ccff7d1fa");

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
    }

    @Test
    void testGetHighestSalaryOfEmployees() {
        ResponseEntity<Integer> response = employeeController.getHighestSalaryOfEmployees();

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();

        // Max Salary taken from debugging server response, leaving here to show debugging, however this would not be a valid test
        Integer maxSalary = 488123;
        assertThat(response.getBody()).isEqualTo(maxSalary);
    }

    @Test
    void testGetTopTenHighestEarningEmployeeNames() {
        ResponseEntity<List<String>> response = employeeController.getTopTenHighestEarningEmployeeNames();

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();

        List<String> topTenEmployees = response.getBody();
        assertThat(topTenEmployees.size()).isEqualTo(10);
    }

    @Test
    void testCreateEmployee() {
        EmployeeInput employeeInput = new EmployeeInput();
        employeeInput.setName("Ed Kinsella");
        employeeInput.setAge(45);
        employeeInput.setTitle("Software Engineer");
        employeeInput.setSalary(1000000);

        ResponseEntity<Employee> response = employeeController.createEmployee(employeeInput);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
    }
}