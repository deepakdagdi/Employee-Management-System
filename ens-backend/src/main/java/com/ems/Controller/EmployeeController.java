package com.ems.Controller;

import com.ems.DTO.EmployeeDTO;
import com.ems.Entity.Employee;
import com.ems.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ems")
@CrossOrigin
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<EmployeeDTO> createEmployee(@RequestBody EmployeeDTO employeeDTO){

        EmployeeDTO employeeDTO1=employeeService.createEmployee(employeeDTO);
        return ResponseEntity.ok(employeeDTO1);

    }

    @GetMapping("{id}")
    public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable ("id") Long employeeId){
       EmployeeDTO employee= employeeService.getEmployeeById(employeeId);
       return ResponseEntity.ok(employee);
    }
    @GetMapping
    public  ResponseEntity<List<EmployeeDTO>>  getAllEmployee(){
        List<EmployeeDTO> list=employeeService.getEmployees();
        return ResponseEntity.ok(list);
    }

    @PutMapping("{id}")
    public ResponseEntity<EmployeeDTO>  updateEmployee(@PathVariable("id") Long employeeId,
                                                        @RequestBody EmployeeDTO employeeDTO){
        EmployeeDTO employeeDTO1=employeeService.updateEmployee(employeeId,employeeDTO);
        return ResponseEntity.ok(employeeDTO1);

    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable ("id") Long employeeId){
        employeeService.deleteEmployee(employeeId);
        return ResponseEntity.ok("Employee Deleted Successfully !");
    }
}
