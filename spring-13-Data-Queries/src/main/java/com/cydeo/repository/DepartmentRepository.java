package com.cydeo.repository;

import com.cydeo.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface DepartmentRepository extends JpaRepository<Department,String> {

    //Display all departments in the Furniture Department
    Optional<Department> findByDepartment(String department);

    //Display all departments in the Health Division
    List<Department> findByDivision(String division);
    List<Department> findByDivisionIs(String division);
    List<Department> findByDivisionEquals(String division);
    List<Department> findAllByDivisionEquals(String division);

    //Display all departments with division name ends with 'ics'
    List<Department> findByDivisionEndsWith(String pattern);

    //Display top 2 departments with division name includes 'Hea' without duplicates
    List<Department> findDistinctTop2ByDivisionContains(String pattern);

    //Display all departments belongs the following divisions Outdoors Fashion Entertainment
    @Query("SELECT d FROM Department d WHERE d.division IN ?1")
    List<Department> retrieveDepartmentByDivision(List<String> divisions);
    //SELECT * FROM Departments WHERE division IN ('Outdoors','Fashion','Entertainment');


}
