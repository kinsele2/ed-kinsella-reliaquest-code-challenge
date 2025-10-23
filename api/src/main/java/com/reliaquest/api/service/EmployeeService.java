package com.reliaquest.api.service;

import com.reliaquest.api.client.EmployeeApiClient;
import com.reliaquest.api.model.Employee;
import com.reliaquest.api.model.EmployeeInput;
import com.reliaquest.api.model.EmployeeResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeApiClient employeeApiClient;

    public List<Employee> getAllEmployees() {
        EmployeeResponseDto<List<Employee>> response = employeeApiClient.fetchAllEmployees();

        if (response == null) {
            log.warn("Received a null response from the server!");
            return Collections.emptyList();
        }

        List<Employee> employees = response.getData();
        if (employees == null) {
            log.warn("Received a response from the server but no employees found!");
            return Collections.emptyList();
        }

        log.info("Successfully received a response from the server, containing {} employees", employees.size());
        return employees;
    }

    /**
     * Re-use the above method, taking advantage of it's error handling.
     * Filter out the employee with the highest salary
     *
     * @return
     */
    public Integer getEmployeeWithHighestSalary() {
        List<Employee> employees = getAllEmployees();

        return employees.stream()
                .filter(employee -> employee.getEmployeeSalary() != null)
                .mapToInt(Employee::getEmployeeSalary)
                .max()
                .orElse(0);
    }

    public List<String> filterTopTenHighestEarningEmployeeNames() {
        List<Employee> employees = getAllEmployees();

        // Filter out employees with null salaries
        List<Employee> validEmployees = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getEmployeeSalary() != null) {
                validEmployees.add(employee);
            }
        }

        validEmployees.sort((salary1, salary2) ->
                salary2.getEmployeeSalary().compareTo(salary1.getEmployeeSalary()));

        // Set an array size to cover if there are less than 10
        int limit = Math.min(10, validEmployees.size());

        List<String> topTenNames = new ArrayList<>();
        for (int i = 0; i < limit; i++) {
            topTenNames.add(validEmployees.get(i).getEmployeeName());
        }

        return topTenNames;
    }

    public Employee getEmployeeByUUID(String id) {
        // Add error handling on the id
        if (id == null || id.trim().isBlank()) {
            throw new IllegalArgumentException("Employee ID cannot be null or empty");
        }

        UUID uuid;

        try {
            uuid = UUID.fromString(id);

        } catch (IllegalArgumentException e) {
            log.error("Invalid UUID format found for: {}", id);
            throw new IllegalArgumentException("Invalid UUID format: " + id, e);
        }

        EmployeeResponseDto<Employee> response = employeeApiClient.fetchEmployeeByUUID(uuid);

        if (response == null) {
            log.warn("Received a null response from the server!");
            return null;
        }

        Employee employee = response.getData();
        if(employee == null) {
            log.warn("No employee was found for UUID: {}", id);
        }

        return employee;
    }

    public Employee createNewEmployee(EmployeeInput employeeInput) {
        if (employeeInput == null) {
            throw new IllegalArgumentException("Employee input cannot be null");
        }

        EmployeeResponseDto<Employee> response = employeeApiClient.createNewEmployee(employeeInput);

        if (response == null) {
            log.warn("Received a null response when attempting to create a new employee");
            return null;
        }

        Employee employee = response.getData();
        if (employee == null) {
            log.warn("Employee creation was successful, however no employee object was returned");
        } else {
            log.info("New Employee successfully created with ID: {}", employee.getId());
        }

        return employee;
    }
}
