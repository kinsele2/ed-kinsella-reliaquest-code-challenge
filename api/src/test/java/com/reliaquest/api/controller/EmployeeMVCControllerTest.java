package com.reliaquest.api.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.reliaquest.api.model.Employee;
import com.reliaquest.api.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(EmployeeController.class)
@ActiveProfiles("test")
public class EmployeeMVCControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private EmployeeService employeeService;

    @Test
    void testGetAllEmployees() throws Exception {
        List<Employee> mockEmployees = Arrays.asList(
                new Employee("12345", "John Doe", 50000, "45", "Software Engineer", "john@example.com"),
                new Employee("54321", "Jane Doe", 60000, "40", "Engineering Manager", "jane@example.com")
        );
        when(employeeService.getAllEmployees()).thenReturn(mockEmployees);

        MvcResult result = mockMvc.perform(get("/api/v1/employee"))
                .andExpect(status().isOk())
                .andReturn();

    }

    @Test
    void testGetTopTenHighestEarningEmployeeNames() throws Exception {
        List<Employee> mockEmployees = Arrays.asList(
                new Employee("1235", "Jane Doeb", 80000, "40", "Engineering Manager", "jane@example.com"),
                new Employee("1242", "Jane Doej", 150000, "40", "Engineering Manager", "jane@example.com"),
                new Employee("1237", "Jane Doed", 100000, "40", "Engineering Manager", "jane@example.com"),
                new Employee("1234", "Jane Doea", 70000, "40", "Engineering Manager", "jane@example.com"),
                new Employee("12345", "John Doe", 50000, "45", "Software Engineer", "john@example.com"),
                new Employee("1236", "Jane Doec", 90000, "40", "Engineering Manager", "jane@example.com"),
                new Employee("1238", "Jane Doef", 110000, "40", "Engineering Manager", "jane@example.com"),
                new Employee("1239", "Jane Doeg", 120000, "40", "Engineering Manager", "jane@example.com"),
                new Employee("54321", "Jane Doe", 60000, "40", "Engineering Manager", "jane@example.com"),
                new Employee("1244", "Jane Doel", 170000, "40", "Engineering Manager", "jane@example.com"),
                new Employee("1241", "Jane Doei", 140000, "40", "Engineering Manager", "jane@example.com"),
                new Employee("1246", "Jane Doen", 190000, "40", "Engineering Manager", "jane@example.com"),
                new Employee("1243", "Jane Doek", 160000, "40", "Engineering Manager", "jane@example.com"),
                new Employee("1240", "Jane Doeh", 130000, "40", "Engineering Manager", "jane@example.com"),
                new Employee("1245", "Jane Doem", 180000, "40", "Engineering Manager", "jane@example.com")
        );
        // This doesn't work, but I used the test to debug the controller method
        when(employeeService.getAllEmployees()).thenReturn(mockEmployees);

        MvcResult result = mockMvc.perform(get("/api/v1/employee/topTenHighestEarningEmployeeNames"))
                .andExpect(status().isOk())
                .andReturn();
    }
}
