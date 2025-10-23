package com.reliaquest.api.model;

import lombok.Data;

@Data
public class EmployeeResponseDto<T> {

    // Keep this generic, so that it can be flexible and apply to all server responses. Types can be applied within the API client as required
    private T data;
    private String status;
    private String error;

}
