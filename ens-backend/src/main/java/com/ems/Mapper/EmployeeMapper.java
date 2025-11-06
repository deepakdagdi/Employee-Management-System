package com.ems.Mapper;

import com.ems.DTO.EmployeeDTO;
import com.ems.Entity.Employee;

public class EmployeeMapper {


 public  static EmployeeDTO mapToEmployeeDTO(Employee employee)
 {
     return  new EmployeeDTO(
       employee.getId(),
       employee.getFirstName(),
       employee.getLastName(),
       employee.getEmail(),
       employee.getPhone(),
       employee.getFee()
     );
 }

 public  static  Employee mapToEmployee(EmployeeDTO employeeDTO){
     return  new Employee(
             employeeDTO.getId(),
             employeeDTO.getFirstName(),
             employeeDTO.getLastName(),
             employeeDTO.getEmail(),
             employeeDTO.getPhone(),
             employeeDTO.getFee()
     );
 }
}
