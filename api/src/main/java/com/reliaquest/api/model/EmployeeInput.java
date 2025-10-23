package com.reliaquest.api.model;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class EmployeeInput {

    // Re-using the defined limits from CreateMockEmployeeInput to provide client-side validation in addition to server-side
    @NotBlank
    private String name;

    @Positive @NotNull private Integer salary;

    @Min(16)
    @Max(75)
    @NotNull private Integer age;

    @NotBlank
    private String title;
}
