package com.neosoft.redis_app.demo.service;

import com.neosoft.redis_app.demo.entity.Employee;

public interface EmployeeService {
    Employee createUser(Employee employee);
    Employee getUserById(int id);
    void deleteUserById(int id);
    Employee updateUser(Employee employee, int id);

}
