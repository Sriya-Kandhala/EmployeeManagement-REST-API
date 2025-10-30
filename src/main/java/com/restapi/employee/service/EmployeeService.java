package com.restapi.employee.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.restapi.employee.exception.EmployeeNotFoundException;
import com.restapi.employee.exception.IllegalDeptArgumentException;
import com.restapi.employee.model.DeptCountDTO;
import com.restapi.employee.model.Employee;
import com.restapi.employee.model.NameSalaryDTO;
import com.restapi.employee.repository.EmployeeRepository;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public Employee saveEmployeeData(Employee employee) {

        // 1. Validate Department
        String dept = employee.getDept();
        if (dept == null || dept.isBlank()) {
            throw new RuntimeException("Department cannot be null or empty");
        }

        if (!(dept.equalsIgnoreCase("HR") || dept.equalsIgnoreCase("Dev") || dept.equalsIgnoreCase("Test"))) {
            throw new IllegalDeptArgumentException("Dept is not valid");
        }

        if (!Character.isUpperCase(dept.charAt(0))) {
            throw new RuntimeException("Department must start with a capital letter");
        }

        // 2. Salary Rules
        double salary = employee.getSalary();
        if (salary > 30000) {
            salary = salary + (salary * 0.10); // 10% bonus
        }

        double pf = salary * 0.05;
        double tax = salary * 0.30;

        employee.setSalary(salary);
        // employee.setPf(pf);
        // employee.setTax(tax);

        
        // 3. Gender Normalization
        String gender = employee.getGender();
        if (gender.equalsIgnoreCase("male")) {
            employee.setGender("Male");
        } else if (gender.equalsIgnoreCase("female")) {
            employee.setGender("Female");
        } else if (gender.equalsIgnoreCase("other")) {
            employee.setGender("Other");
        } else {
            throw new RuntimeException("Invalid gender: only Male/Female/Other allowed");
        }

        return employeeRepository.save(employee);
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public Employee getEmployeeById(Long id) {
        Optional<Employee> optionalEmp = employeeRepository.findById(id);
        return optionalEmp.orElseThrow(() -> new EmployeeNotFoundException(
                "The employee id " + id + " is not available"));
    }

    public void deleteEmployeeById(Long id) {
        if (employeeRepository.existsById(id)) {
            employeeRepository.deleteById(id);
        } else {
            throw new EmployeeNotFoundException("No id data found");
        }
    }

    public Employee updatedEmployeeById(Long id, Employee updatedEmployeeData) {
        Optional<Employee> optionalEmployee = employeeRepository.findById(id);
        Employee existingEmployee = optionalEmployee.orElseThrow(() -> new EmployeeNotFoundException(
                "Employee data with id " + id + " is not available"));

        existingEmployee.setName(updatedEmployeeData.getName());
        existingEmployee.setSalary(updatedEmployeeData.getSalary());
        existingEmployee.setDept(updatedEmployeeData.getDept());
        existingEmployee.setGender(updatedEmployeeData.getGender());

        return employeeRepository.save(existingEmployee);
    }

    public Employee updateEmployee(Long id, Map<String, Object> updateEmployee) {
        Optional<Employee> optionalEmployee = employeeRepository.findById(id);
        Employee existEmployee = optionalEmployee.orElseThrow(
                () -> new EmployeeNotFoundException("Employee with id is not found"));

        updateEmployee.forEach((k, v) -> {
            switch (k) {
                case "name":
                    existEmployee.setName((String) v);
                    break;
                case "salary":
                    existEmployee.setSalary((Double) v);
                    break;
                case "dept":
                    existEmployee.setDept((String) v);
                    break;
                case "gender":
                    existEmployee.setGender((String) v);
                    break;
                default:
                    throw new IllegalArgumentException("Argument is not available");
            }
        });

        return employeeRepository.save(existEmployee);
    }

    public List<Employee> saveAllEmployees(List<Employee> employees) {
        return employeeRepository.saveAll(employees);
    }

    public Long getEmployeesCount() {
        return employeeRepository.count();
    }

    public void deleteAllEmployees() {
        employeeRepository.deleteAll();
    }

    public Employee getEmployeeByEmail(String email) {
        Optional<Employee> optionalEmployee = employeeRepository.findByEmail(email);
        return optionalEmployee.orElseThrow(() -> new EmployeeNotFoundException(
                "Employee data with Email " + email + " is not available"));
    }

    public List<Employee> getEmployeeByGender(String gender) {
        return employeeRepository.findByGender(gender);
    }

    public List<Employee> getEmployeeByDeptAndGender(String dept, String gender) {
        return employeeRepository.findByDeptAndGender(dept, gender);
    }

    public List<Employee> getEmployeeByDeptOrGender(String dept, String gender) {
        return employeeRepository.findByDeptOrGender(dept, gender);
    }

    public List<Employee> getEmployeeByMinSalary(double salary) {
        return employeeRepository.findBySalaryGreaterThanEqual(salary);
    }

    public List<Employee> getEmployeeByMaxSalary(double salary) {
        return employeeRepository.findBySalaryLessThanEqual(salary);
    }

    public List<Employee> getEmployeeBySalaryBetween(double minSalary, double maxSalary) {
        return employeeRepository.findBySalaryBetween(minSalary, maxSalary);
    }

    public List<NameSalaryDTO> getNameAndSalaryByDept(String dept) {
        return employeeRepository.findNameAndSalaryByDept(dept);
    }

    public List<NameSalaryDTO> getNameAndSalary() {
        return employeeRepository.findNameAndSalary();
    }

    public List<DeptCountDTO> getDeptCount() {
        return employeeRepository.findDeptEmployeeCount();
    }

    public List<DeptCountDTO> getDeptWithMinEmployee(Long minCount) {
        return employeeRepository.findDeptWithMinEmployees(minCount);
    }

    public List<Employee> getEmployees(String dept, String gender, double minSalary, double maxSalary) {
        return employeeRepository.searchEmployees(dept, gender, minSalary, maxSalary);
    }

}

