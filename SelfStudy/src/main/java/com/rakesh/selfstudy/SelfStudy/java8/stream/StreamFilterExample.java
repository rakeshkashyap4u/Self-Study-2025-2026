package com.rakesh.selfstudy.SelfStudy.java8.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamFilterExample {
	
	public static void main(String[] args) {
		   List<Employee> employees = Arrays.asList(
		            new Employee("Amit", "IT", 50000),
		            new Employee("Ravi", "HR", 40000),
		            new Employee("Kiran", "IT", 55000),
		            new Employee("Sita", "Finance", 60000),
		            new Employee("Raj", "Finance", 65000),
		            new Employee("xyz", "Finance", 65000)
		        );
		   
		   List<Employee> emp = employees.stream().filter(a-> a.getName().contains("i")).collect(Collectors.toList());
		   System.out.println(emp);
	}

}
