package com.neosoft.redis_app.demo.controller;

import com.neosoft.redis_app.demo.entity.Employee;
import com.neosoft.redis_app.demo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("users")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/register")
    public ResponseEntity<Employee> saveEmployee(@RequestBody Employee employee){
        Employee user = employeeService.createUser(employee);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }
    @GetMapping("/user/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable int id){
         return new ResponseEntity<>(employeeService.getUserById(id), HttpStatus.OK);
    }
    @DeleteMapping("/user/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable int id){
        employeeService.deleteUserById(id);
        return new ResponseEntity<>("User deleted successfully",HttpStatus.OK);
    }
    @PutMapping("/user/update/{id}")
    public ResponseEntity<String> updateEmployee(@RequestBody Employee employee, @PathVariable int id){
        employeeService.updateUser(employee, id);
        return new ResponseEntity<>("User updated successfully",HttpStatus.OK);
    }
}
