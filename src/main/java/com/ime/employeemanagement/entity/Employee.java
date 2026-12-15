package com.ime.employeemanagement.entity;


import jakarta.persistence.Column;
import jakarta.persistence.*;

import java.math.BigDecimal;

//Entity Contains all the data regarding the entities present in the database.


@Entity
@Table(name = "employees")

public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "employee_code", nullable = false, unique = true)
    private String employeeCode;

    @Column(name = "first_name", nullable = false)
    private  String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "phone")
    private String phone;

    @Column(name = "department")
    private  String department;

    @Column(name = "designation")
    private String designation;

    @Column(name = "salary", precision = 12, scale = 2)
    private BigDecimal salary;

    @Column(name = "joining_date")
    private String joiningDate;

    @Column(name = "status")
    private String status;

    public Employee(){}





}
