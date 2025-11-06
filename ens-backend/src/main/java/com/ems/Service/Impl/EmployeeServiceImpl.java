package com.ems.Service.Impl;

import com.ems.DTO.EmployeeDTO;
import com.ems.Entity.Employee;
import com.ems.Exception.ResourceNotFoundException;
import com.ems.Mapper.EmployeeMapper;
import com.ems.Repository.EmployeeRepository;
import com.ems.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public EmployeeDTO createEmployee(EmployeeDTO employeeDTO) {

        Employee employee=EmployeeMapper.mapToEmployee(employeeDTO);
        Employee employee1=employeeRepository.save(employee);
        return  EmployeeMapper.mapToEmployeeDTO(employee1);


    }

    @Override
    public EmployeeDTO getEmployeeById(Long employeeId) {
        Employee employee=employeeRepository.findById(employeeId).orElseThrow(()-> new ResourceNotFoundException("Given EmployeeId employee is not found"));
       return  EmployeeMapper.mapToEmployeeDTO(employee);

    }

    @Override
    public List<EmployeeDTO> getEmployees() {
        List<Employee> list=employeeRepository.findAll();
       return  list.stream().map((employee)-> EmployeeMapper.mapToEmployeeDTO(employee)).collect(Collectors.toList());

    }

    @Override
    public EmployeeDTO updateEmployee(Long employeeId, EmployeeDTO employeeDTO) {
        Employee employee=employeeRepository.findById(employeeId).orElseThrow(()-> new ResourceNotFoundException("Given EmployeeId Employee Is Not Found"));

        employee.setFirstName(employeeDTO.getFirstName());
        employee.setLastName(employeeDTO.getLastName());
        employee.setEmail(employeeDTO.getEmail());
        employee.setPhone(employeeDTO.getPhone());
        employee.setFee(employeeDTO.getFee());
        Employee saveEmployee= employeeRepository.save(employee);
        return EmployeeMapper.mapToEmployeeDTO(saveEmployee);
    }

    @Override
    public void deleteEmployee(Long employeeId) {

        Employee employee=employeeRepository.findById(employeeId).orElseThrow(()-> new ResourceNotFoundException("Given EmployeeId Employee Is Not Found"));

         employeeRepository.deleteById(employeeId);
    }


}
