package com.wipro.mvc.service;

import com.wipro.mvc.entity.Employee;
import com.wipro.mvc.exception.EmployeeNotFoundException;
import com.wipro.mvc.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    public Employee createEmployee(Employee emp) {
        return repo.save(emp);
    }

    public Employee getEmployeeById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id " + id));
    }

    public Employee getEmployeeByName(String name) {
        return repo.findByEmpName(name)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with name " + name));
    }

    public Employee updateEmployee(Long id, Employee emp) {
        Employee existing = getEmployeeById(id);
        existing.setEmpName(emp.getEmpName());
        existing.setSalary(emp.getSalary());
        existing.setType(emp.getType());
        existing.setAddress(emp.getAddress());
        existing.setDepartment(emp.getDepartment());
        return repo.save(existing);
    }

    public void deleteEmployee(Long id) {
        repo.deleteById(id);
    }

    public List<Employee> getAllEmployees() {
        return repo.findAll();
    }
}
