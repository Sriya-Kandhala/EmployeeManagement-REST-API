package com.restapi.employee.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.restapi.employee.model.AppInfo;
import com.restapi.employee.model.DeptCountDTO;
import com.restapi.employee.model.Employee;
import com.restapi.employee.model.NameSalaryDTO;
import com.restapi.employee.model.ServerInfo;
import com.restapi.employee.model.SystemDetails;
import com.restapi.employee.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @GetMapping("/greet")
    public String greeting() {
        return "Welcome to Rest Api's...";
    }

    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/save")
    public ResponseEntity<Employee> saveEmployee(@RequestBody @Valid Employee employee) {
        Employee savedEmployee = employeeService.saveEmployeeData(employee);
        return ResponseEntity.status(HttpStatus.CREATED)
                .header("info", "data saved successfully")
                .body(savedEmployee);
    }

    @GetMapping("/getall")
    public ResponseEntity<List<Employee>> getEmployees() {
        List<Employee> employees = employeeService.getAllEmployees();
        return ResponseEntity.status(HttpStatus.OK)
                .header("info", "data retrieved successfully")
                .body(employees);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable("id") Long id) {
        Employee employee = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(employee);
    }

    // getEmployeeByEmail
    @GetMapping("/search1")
    public ResponseEntity<Employee> getEmployeeByEmail(@RequestParam("email") String email) {
        Employee employee = employeeService.getEmployeeByEmail(email);
        return ResponseEntity.ok(employee);
    }

    // getEmployeeByGender
    @GetMapping("/search2")
    public ResponseEntity<List<Employee>> getEmployeeByGender(@RequestParam("gender") String gender) {
        List<Employee> employees = employeeService.getEmployeeByGender(gender);
        return ResponseEntity.ok(employees);
    }

    // getEmployeeByDeptAndGender
    @GetMapping("/search3")
    public ResponseEntity<List<Employee>> getEmployeeByDeptAndGender(@RequestParam("dept") String dept,
                                                                     @RequestParam("gender") String gender) {
        List<Employee> employees = employeeService.getEmployeeByDeptAndGender(dept, gender);
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/search4")
    public ResponseEntity<List<Employee>> getEmployeeByDeptOrGender(@RequestParam("dept") String dept,
                                                                    @RequestParam("gender") String gender) {
        List<Employee> employees = employeeService.getEmployeeByDeptOrGender(dept, gender);
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/search5")
    public ResponseEntity<List<Employee>> getEmployeeByMinSalary(@RequestParam("salary") double salary) {
        List<Employee> employees = employeeService.getEmployeeByMinSalary(salary);
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/search6")
    public ResponseEntity<List<Employee>> getEmployeeByMaxSalary(@RequestParam("salary") double salary) {
        List<Employee> employees = employeeService.getEmployeeByMaxSalary(salary);
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/search7")
    public ResponseEntity<List<Employee>> getEmployeeBySalaryBetween(@RequestParam("minSalary") double minSalary,
                                                                     @RequestParam("maxSalary") double maxSalary) {
        List<Employee> employees = employeeService.getEmployeeBySalaryBetween(minSalary, maxSalary);
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/nameandsalary")
    public ResponseEntity<List<NameSalaryDTO>> getNameAndSalary() {
        List<NameSalaryDTO> employees = employeeService.getNameAndSalary();
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/nameandsalarybydept")
    public ResponseEntity<List<NameSalaryDTO>> getNameAndSalaryByDept(@RequestParam("dept") String dept) {
        List<NameSalaryDTO> employees = employeeService.getNameAndSalaryByDept(dept);
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/dept-count")
    public ResponseEntity<List<DeptCountDTO>> getEmployeeDeptCount() {
        List<DeptCountDTO> employees = employeeService.getDeptCount();
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/dept-count-filtered")
    public ResponseEntity<List<DeptCountDTO>> getDeptWithMinEmployee(@RequestParam("minCount") Long minCount) {
        List<DeptCountDTO> employees = employeeService.getDeptWithMinEmployee(minCount);
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/search")
    public ResponseEntity<List<Employee>> getEmployees(@RequestParam("dept") String dept,
                                                       @RequestParam("gender") String gender,
                                                       @RequestParam("minSalary") double minSalary,
                                                       @RequestParam("maxSalary") double maxSalary) {
        List<Employee> employees = employeeService.getEmployees(dept, gender, minSalary, maxSalary);
        return ResponseEntity.ok(employees);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable("id") Long id) {
        employeeService.deleteEmployeeById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable("id") Long id,
                                                   @RequestBody Employee updatedEmployeeData) {
        Employee employee = employeeService.updatedEmployeeById(id, updatedEmployeeData);
        return ResponseEntity.status(HttpStatus.OK)
                .header("info", "data updated successfully")
                .body(employee);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Employee> setEmployee(@PathVariable("id") Long id,
                                                @RequestBody Map<String, Object> updateEmployee) {
        Employee employee = employeeService.updateEmployee(id, updateEmployee);
        return ResponseEntity.status(HttpStatus.OK)
                .header("info", "data updated successfully")
                .body(employee);
    }

    @PostMapping("/saveAll")
    public ResponseEntity<List<Employee>> createAllEmployees(@RequestBody List<Employee> employees) {
        List<Employee> savedEmployees = employeeService.saveAllEmployees(employees);
        return ResponseEntity.status(HttpStatus.CREATED)
                .header("info", "data saved successfully")
                .body(savedEmployees);
    }

    @GetMapping("/count")
    public ResponseEntity<Long> getAllEmployees() {
        Long count = employeeService.getEmployeesCount();
        return ResponseEntity.status(HttpStatus.OK)
                .header("info", "count retrieved successfully")
                .body(count);
    }

    @DeleteMapping("/deleteAll")
    public ResponseEntity<Void> deleteAllEmployees() {
        employeeService.deleteAllEmployees();
        return ResponseEntity.noContent().build();
    }

    @Autowired
    private AppInfo appInfo;

    @GetMapping("/appInfo")
    public ResponseEntity<AppInfo> applicationInfo() {
        return ResponseEntity.status(HttpStatus.OK)
                .header("info", "app information")
                .body(appInfo);
    }

    @Autowired
    private ServerInfo serverInfo;

    @GetMapping("/serverInfo")
    public ResponseEntity<ServerInfo> serverInfo() {
        return ResponseEntity.status(HttpStatus.OK)
                .header("info", "server information")
                .body(serverInfo);
    }

    @Autowired
    private SystemDetails systemDetails;

    @GetMapping("/systemDetails")
    public ResponseEntity<SystemDetails> systemInfo() {
        return ResponseEntity.status(HttpStatus.OK)
                .header("info", "system info details")
                .body(systemDetails);
    }
}

