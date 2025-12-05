package com.rakesh.selfstudy.SelfStudy.java8.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupingWithMapToInt {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
            new Employee("Amit", "IT", 50000),
            new Employee("Ravi", "HR", 40000),
            new Employee("Kiran", "IT", 55000),
            new Employee("Sita", "Finance", 60000),
            new Employee("Raj", "Finance", 65000)
        );

        Map<String, Double> avgSalaryByDept = employees.stream()
            .collect(Collectors.groupingBy(
                Employee::getDept,
                Collectors.averagingInt(Employee::getSalary)
            ));

        System.out.println(avgSalaryByDept);
        
        Map<String, Integer> totalSalaryByDept = employees.stream()
        	    .collect(Collectors.groupingBy(
        	        Employee::getDept,
        	        Collectors.summingInt(Employee::getSalary)
        	    ));
            System.out.println(totalSalaryByDept);
            
            
           
    }
}