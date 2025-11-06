package com.ems.Service;


import com.ems.DTO.EmployeeDTO;
import com.ems.Entity.Employee;

import java.util.List;

public interface EmployeeService {

    public EmployeeDTO createEmployee(EmployeeDTO employeeDTO);

    public EmployeeDTO getEmployeeById(Long employeeId);

    public List<EmployeeDTO> getEmployees();

    public EmployeeDTO updateEmployee(Long employeeId , EmployeeDTO employeeDTO);

    public void deleteEmployee(Long employeeId);


}
