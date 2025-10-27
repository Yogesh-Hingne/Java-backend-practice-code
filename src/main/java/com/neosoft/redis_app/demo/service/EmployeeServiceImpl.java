package com.neosoft.redis_app.demo.service;

import com.neosoft.redis_app.demo.entity.Employee;
import com.neosoft.redis_app.demo.repo.EmployeeRepo;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    private EmployeeRepo employeeRepo;
    public EmployeeServiceImpl(EmployeeRepo employeeRepo) {
        this.employeeRepo = employeeRepo;
    }
    @Override
    public Employee createUser(Employee employee){
        return employeeRepo.save(employee);
    }

    @Override
    @Cacheable(value="employee",key="#id")
    public Employee getUserById(int id) {
        return employeeRepo.findById(id).orElseThrow(()->new RuntimeException("Employee not found"));
    }
    @Override
    @CacheEvict(value = "employee", key="#id")
    public void deleteUserById(int id) {
        employeeRepo.deleteById(id);
    }

    @Override
    @CachePut(value= "employee", key="#employee.getId()")
    public Employee updateUser(Employee employee, int id) {
        Employee emp = employeeRepo.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
        emp.setId(employee.getId());
        emp.setName(employee.getName());
        emp.setSalary(employee.getSalary());
        return employeeRepo.save(emp);
    }
}
