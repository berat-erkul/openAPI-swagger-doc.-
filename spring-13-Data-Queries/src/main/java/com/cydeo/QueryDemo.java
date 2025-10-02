package com.cydeo;

import com.cydeo.repository.DepartmentRepository;
import com.cydeo.repository.EmployeeRepository;
import com.cydeo.repository.RegionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class QueryDemo implements CommandLineRunner {

    private final RegionRepository regionRepository;
    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;

    public QueryDemo(RegionRepository regionRepository, DepartmentRepository departmentRepository, EmployeeRepository employeeRepository) {
        this.regionRepository = regionRepository;
        this.departmentRepository = departmentRepository;
        this.employeeRepository = employeeRepository;
    }

    @Override
    public void run(String... args) throws Exception {
//        System.out.println("------------REGIONS--------------");
//        System.out.println("regionRepository.findByCountry(\"Canada\") = " + regionRepository.findByCountry("Canada"));
//        System.out.println("regionRepository.findByCountry(\"Asia\") = " + regionRepository.findByCountry("Asia"));
//        System.out.println("regionRepository.findByCountryContains(\"United\") = " + regionRepository.findByCountryContains("United"));
//        System.out.println("regionRepository.findByCountryContainsOrderByRegion(\"United\") = " + regionRepository.findByCountryContainsOrderByRegion("United"));
//        System.out.println("regionRepository.findTop2ByCountry(\"United States\") = " + regionRepository.findTop2ByCountry("United States"));
//        System.out.println("regionRepository.findTopByCountry(\"Canada\") = " + regionRepository.findTopByCountry("Canada"));
//        System.out.println("regionRepository.findFirst2ByCountry(\"United States\") = " + regionRepository.findFirst2ByCountry("United States"));
//        System.out.println("regionRepository.findTopByCountryContainsOrderByRegion(\"United\") = " + regionRepository.findTopByCountryContainsOrderByRegionDesc("United"));
//
//        System.out.println("------------DEPARTMENTS--------------");
//        System.out.println("findByDepartment:"+departmentRepository.findByDepartment("Furniture").get());
//        System.out.println("findByDivision:"+departmentRepository.findByDivision("Health"));
//        System.out.println("findByDivisionEndsWith:"+departmentRepository.findByDivisionEndsWith("ics"));
//        System.out.println("findDistinctTop2ByDivisionContains:"+departmentRepository.findDistinctTop2ByDivisionContains("Hea"));
//
//        System.out.println("------------EMPLOYEES--------------");
//        System.out.println("FirstAndLastName: "+employeeRepository.findByFirstNameAndLastName("Jania","Gresly"));
//        System.out.println("FirstAndLastName: "+employeeRepository.findByFirstNameOrLastName("Jania","Gresly"));
//        System.out.println("SalaryGreaterThan: "+employeeRepository.findBySalaryGreaterThan(165000));
//        System.out.println("CountSalaryGreaterThan: "+employeeRepository.countBySalaryGreaterThan(165000));
//        System.out.println("EmailIsNull: "+employeeRepository.findByEmailIsNull());
//        System.out.println("Division: "+employeeRepository.findByDepartmentDivision("Electronics"));
//        System.out.println("Country: "+employeeRepository.findByRegionCountry("Canada"));
//        System.out.println("CountryCount: "+employeeRepository.countByRegionCountry("United States"));
//        System.out.println("JPQL All Employees: "+employeeRepository.retrieveAllEmployees());
//        System.out.println("JPQL Email: "+employeeRepository.retrieveEmployeeDetail());
//        System.out.println("JPQL Salary: "+employeeRepository.retrieveEmployeeSalary());
//        System.out.println("List of Employees Firstname Salary: "+employeeRepository.retrieveEmployeeFirstNamesGreaterThanSalary(165000));
//        System.out.println("List of Employees Emails Salary: "+employeeRepository.retrieveEmployeeSalaryBetween(163000,167000));
//        System.out.println(employeeRepository.retrieveFirstNameOrSalary("Barrett",119848));
        System.out.println(employeeRepository.retrieveEmployeeByCountry("Canada"));
        System.out.println(employeeRepository.retrieveEmployeeByDivision("Health"));


    }
}
