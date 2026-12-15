package com.ime.employeemanagement.service;
import com.ime.employeemanagement.dto.EmployeeDTO;
import com.ime.employeemanagement.entity.Employee;
import com.ime.employeemanagement.exception.DuplicateResourceException;
import com.ime.employeemanagement.exception.ResourceNotFoundException;
import com.ime.employeemanagement.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.util.BeanUtil;

import java.util.List;

//The service holds the business logic (the rules) of the application.
//The Controller calls the Service, and the Service calls the Repository.

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository){
        this.employeeRepository = employeeRepository;
    }

    //CREATE EMPLOYEE

    @Transactional
    public EmployeeDTO createEmployee(EmployeeDTO employeeDTO){

        if (employeeRepository.existsByEmail(employeeDTO.getEmail())) {
            throw new DuplicateResourceException("Email already exists: " + employeeDTO.getEmail());
        }
        if (employeeRepository.existsByEmployeeCode(employeeDTO.getEmployeeCode())) {
            throw new DuplicateResourceException("Employee code already exists: " + employeeDTO.getEmployeeCode());
        }

        Employee employee = new Employee();
        BeanUtils.copyProperties(employeeDTO, employee, "id");
        return convertToDTO(employeeRepository.save(employee));

    }

    //READ ALL

    @Transactional(readOnly = true)
    public List<EmployeeDTO> getAllEmployees(){
        return employeeRepository.findAll().stream().map(this::convertToDTO).toList();
    }

    //READ ONE
    @Transactional(readOnly = true)
    public EmployeeDTO getEmployeeById(Long id){
        return  convertToDTO(findEmployeeOrThrow(id));
    }

    //UPDATE
    @Transactional
    public EmployeeDTO updateEmployee(Long id, EmployeeDTO employeeDTO) {
        Employee employee = findEmployeeOrThrow(id);

        if (!employee.getEmail().equals(employeeDTO.getEmail())) {
            checkEmailNotTaken(employeeDTO.getEmail());
        }
        if (!employee.getEmployeeCode().equals(employeeDTO.getEmployeeCode())) {
            checkEmployeeCodeNotTaken(employeeDTO.getEmployeeCode());
        }

        BeanUtils.copyProperties(employeeDTO, employee, "id");

        return convertToDTO(employeeRepository.save(employee));
    }

    @Transactional
    public void deleteEmployee(Long id) {
        employeeRepository.delete(findEmployeeOrThrow(id));
    }

    // ---------- HELPER METHODS ----------

    // Returns the employee if found; otherwise the lambda creates and throws a 404 error
    private Employee findEmployeeOrThrow(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
    }

    private void checkEmailNotTaken(String email) {
        if (employeeRepository.existsByEmail(email)) {
            throw new DuplicateResourceException("Email already exists: " + email);
        }
    }

    private void checkEmployeeCodeNotTaken(String employeeCode) {
        if (employeeRepository.existsByEmployeeCode(employeeCode)) {
            throw new DuplicateResourceException("Employee code already exists: " + employeeCode);
        }
    }

    private EmployeeDTO convertToDTO(Employee employee) {
        EmployeeDTO employeeDTO = new EmployeeDTO();
        BeanUtils.copyProperties(employee, employeeDTO);
        return employeeDTO;
    }

}
