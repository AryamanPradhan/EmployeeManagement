package com.ime.employeemanagement.dto;

//  A DTO defines the shape of the JSON data that the API receives
//  from the client (Postman) and sends back in responses.

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class EmployeeDTO {

    private Long id;

    @NotBlank(message = "Employee code is required")
    private String employeeCode;

    @NotBlank(message = "First name is required ")
    private String firstName;

    @NotBlank(message = "Last name is required")
    private String lastName;

    @NotBlank(message = "Email is required")
    @Email(message = "Email is not valid")
    private String email;

    @Pattern(regexp = "^[0-9]{10}$", message = "Phone must be 10 digits")
    private String phone;

    private String department;

    private String designation;

    @Positive(message = "Salary must be positive")
    private BigDecimal salary;

    @PastOrPresent(message = "Joining date cannot be in future")
    private LocalDate joiningDate;

    private String status;

    public EmployeeDTO(){}

}
