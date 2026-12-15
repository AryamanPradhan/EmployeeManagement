package com.ime.employeemanagement.repository;

import com.ime.employeemanagement.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

// The repository is the layer that talks to the database.
// All saving, reading, updating and deleting of employees goes through here.

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    boolean existsByEmail(String email);

    boolean existsByEmployeeCode(String employeeCode);

}
