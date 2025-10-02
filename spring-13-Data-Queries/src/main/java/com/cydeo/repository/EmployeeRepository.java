package com.cydeo.repository;

import com.cydeo.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee,Integer> {

    //Display all employees with email address ""
    List<Employee> findByEmail(String email);

    //Display all employees with firstname "" and lastname ""
    List<Employee> findByFirstNameAndLastName(String firstname,String lastname);

    //Display all employees with firstname "" or lastname ""
    List<Employee> findByFirstNameOrLastName(String firstname,String lastname);

    //Display all employees where first is not ""
    List<Employee> findByFirstNameIsNot(String firstname);

    //Display all employees where last name starts with ""
    List<Employee> findByLastNameStartsWith(String pattern);

    //Display all employees with salary higher than ""
    List<Employee> findBySalaryGreaterThan(Integer salary);

    //Display all employees with salary less than ""
    List<Employee> findAllBySalaryLessThan(Integer salary);

    //How many employees making more than ""
    Integer countBySalaryGreaterThan(Integer salary);

    //Display all employees that has been hired between "" and ""
    List<Employee> findByHireDateBetween(LocalDate startDate,LocalDate endDate);

    //Display all employees where salaries greater and equal to "" in order-salary
    List<Employee> findBySalaryGreaterThanEqualOrderBySalaryDesc(Integer salary);

    //Display top 3 unique employees that is making less than ""
    List<Employee> findDistinctTop3BySalaryLessThan(Integer salary);

    //Display all employees that do not have email address;
    List<Employee> findByEmailIsNull();

    //Display all employees who are working in division "Health"
    List<Employee> findByDepartmentDivision(String division);

    //Display all employees who are working in country "" -Canada
    List<Employee> findByRegionCountry(String country);

    Integer countByRegionCountry(String country);


    @Query("SELECT e FROM Employee e")  //SELECT * FROM employees
    List<Employee> retrieveAllEmployees();

    @Query("SELECT e FROM Employee e WHERE e.email = 'amcnee1@google.es'")
    Employee retrieveEmployeeDetail();

    @Query("SELECT e.salary FROM Employee e WHERE e.email = 'amcnee1@google.es'")
    Integer retrieveEmployeeSalary();

    //Equal
    @Query("SELECT e FROM Employee e WHERE e.salary = ?1")
    List<Employee> retrieveEmployeeSalaryEqual(int salary);

    //NotEqual
    @Query("SELECT e FROM Employee e WHERE e.salary <> ?1")
    List<Employee> retrieveEmployeeSalaryNotEqual(int salary);

    //Like / contains / starts-ends with
    @Query("SELECT e FROM Employee e WHERE e.firstName LIKE CONCAT('%',?1,'%')")
    List<Employee> retrieveEmployeeFirstNameLike(String pattern);

    //Less than
    @Query("SELECT e FROM Employee e WHERE e.salary < ?1")
    List<Employee> retrieveEmployeeSalaryLessThan(Integer salary);

    //Greater than
    @Query("SELECT e.firstName FROM Employee e WHERE e.salary > ?1")
    List<String> retrieveEmployeeFirstNamesGreaterThanSalary(Integer salary);

    //Between
    @Query("SELECT e.email FROM Employee e WHERE e.salary BETWEEN ?1 AND ?2")
    List<String> retrieveEmployeeSalaryBetween(Integer salaryStart,Integer salaryEnd);

    //Before
    @Query("SELECT e FROM Employee e WHERE e.hireDate > ?1")
    List<Employee> retrieveEmployeeHireDateBefore(LocalDate date);

    //Null
    @Query("SELECT e FROM Employee e WHERE e.email IS NULL")
    List<Employee> retrieveEmployeeEmailIsNull();

    //NotNull
    @Query("SELECT e FROM Employee e WHERE e.email IS NOT NULL")
    List<Employee> retrieveEmployeeEmailIsNotNull();

    //Sorting in Asc Order
    @Query("SELECT e FROM Employee e ORDER BY e.salary")
    List<Employee> retrieveEmployeeSalaryOrderAsc();

    //Sorting in Desc Order
    @Query("SELECT e FROM Employee e ORDER BY e.salary DESC")
    List<Employee> retrieveEmployeeSalaryOrderDesc();

    //Named Parameter
    @Query("SELECT e FROM Employee e WHERE e.salary = :salary")
    List<Employee> retrieveEmployeeSalary(@Param("salary") int salary);

    @Query("SELECT e FROM Employee e WHERE e.firstName = :name OR e.salary = :salary")
    List<Employee> retrieveFirstNameOrSalary(@Param("name") String firstName,@Param("salary") Integer salary);

    //Display all employees who are working in division "Health"
    @Query("SELECT e FROM Employee e WHERE e.department.division = ?1")
    List<Employee> retrieveEmployeeByDivision(String division);

    //Display all employees who are working in country "" -Canada
    @Query("SELECT e FROM Employee e WHERE e.region.country = ?1")
    List<Employee> retrieveEmployeeByCountry(String country);

    //Named Parameter
    @Query(value = "SELECT * FROM employees WHERE salary = :salary",nativeQuery = true)
    List<Employee> retrieveEmployeeSalaryNative(@Param("salary") int salary);


}
