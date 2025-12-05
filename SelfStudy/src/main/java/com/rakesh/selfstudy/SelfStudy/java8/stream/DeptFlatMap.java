package com.rakesh.selfstudy.SelfStudy.java8.stream;



import java.util.*;
import java.util.stream.*;

public class DeptFlatMap {
    public static void main(String[] args) {
        List<Department> departments = Arrays.asList(
            new Department("IT", Arrays.asList(new Employee1("Alice"), new Employee1("Bob"))),
            new Department("HR", Arrays.asList(new Employee1("Charlie"), new Employee1("David")))
        );

        // Get all employee names across all departments
        List<String> employeeNames = departments.stream()
                                                .flatMap(dept -> dept.getEmployees().stream())
                                                .map(Employee1::getName)
                                                .collect(Collectors.toList());

        System.out.println(employeeNames); // Output: [Alice, Bob, Charlie, David]
    }
}


class Employee1 {
    String name;
    Employee1(String name) { this.name = name; }
    public String getName() { return name; }
}

class Department {
    String deptName;
    List<Employee1> employees;
    Department(String deptName, List<Employee1> employees) {
        this.deptName = deptName;
        this.employees = employees;
    }
    public List<Employee1> getEmployees() { return employees; }
}
