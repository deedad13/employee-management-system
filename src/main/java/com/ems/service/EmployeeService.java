package com.ems.service;

import com.ems.model.Employee;
import com.ems.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public Employee addEmployee(Employee employee) {
        return repository.save(employee);
    }

    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    public Optional<Employee> getEmployeeById(Long id) {
        return repository.findById(id);
    }

    public Optional<Employee> updateEmployee(Long id, Employee updatedDetails) {
        return repository.findById(id).map(existing -> {
            existing.setName(updatedDetails.getName());
            existing.setEmail(updatedDetails.getEmail());
            existing.setDepartment(updatedDetails.getDepartment());
            existing.setSalary(updatedDetails.getSalary());
            return repository.save(existing);
        });
    }

    public boolean deleteEmployee(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
