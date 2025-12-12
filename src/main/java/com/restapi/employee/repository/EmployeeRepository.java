package com.restapi.employee.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.restapi.employee.model.DeptCountDTO;
import com.restapi.employee.model.Employee;
import com.restapi.employee.model.NameSalaryDTO;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Optional<Employee> findByEmail(String email);

    List<Employee> findByGender(String gender);

    List<Employee> findByDeptAndGender(String dept, String gender);

    List<Employee> findByDeptOrGender(String dept, String gender);

    List<Employee> findBySalaryGreaterThanEqual(double salary);

    List<Employee> findBySalaryLessThanEqual(double salary);

    List<Employee> findBySalaryBetween(double minSalary, double maxSalary);

    @Query("SELECT new com.restapi.employee.model.NameSalaryDTO(e.name, e.salary) FROM Employee e")
    List<NameSalaryDTO> findNameAndSalary();

    @Query("SELECT new com.restapi.employee.model.NameSalaryDTO(e.name, e.salary) FROM Employee e WHERE e.dept = :dept")
    List<NameSalaryDTO> findNameAndSalaryByDept(@Param("dept") String dept);

    @Query("SELECT new com.restapi.employee.model.DeptCountDTO(e.dept, COUNT(e)) FROM Employee e GROUP BY e.dept")
    List<DeptCountDTO> findDeptEmployeeCount();

    @Query("SELECT new com.restapi.employee.model.DeptCountDTO(e.dept, COUNT(e)) FROM Employee e GROUP BY e.dept HAVING COUNT(e) > :minCount")
    List<DeptCountDTO> findDeptWithMinEmployees(@Param("minCount") Long minCount);

    @Query("SELECT e FROM Employee e WHERE e.dept = :dept AND e.gender = :gender AND e.salary BETWEEN :minSalary AND :maxSalary")
    List<Employee> searchEmployees(
            @Param("dept") String dept,
            @Param("gender") String gender,
            @Param("minSalary") double minSalary,
            @Param("maxSalary") double maxSalary
    );

}


