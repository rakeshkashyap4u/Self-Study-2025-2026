package com.rakesh.selfstudy.SelfStudy.java8.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamMapExample {
	
	public static void main(String[] args) {
		//Example 1: Convert strings to uppercase
		List<String> names = List.of("amit", "ravi", "kiran");
		
	   List<String> mapped1 = names.stream().map(a-> a.toUpperCase()).collect(Collectors.toList());
	   System.out.println(mapped1);
	   
	 //Example 1: Convert first strings to uppercase
	   
	   List<String> mapped2 = names.stream().map(a-> a.substring(0,1).toUpperCase()+a.substring(1)).collect(Collectors.toList());
		
	   System.out.println(mapped2);
	   
	   MyInt formatter1 = word -> 
       word.substring(0, 1).toUpperCase() + word.substring(1);
       
       MyInt formatter2 = word -> 
       word.toUpperCase() + " KUMAR";
       
       List<String> mapped3 = names.stream().map(formatter1::trasform).collect(Collectors.toList());
       System.out.println(mapped3);
       List<String> mapped4 = names.stream().map(formatter2::trasform).collect(Collectors.toList());
       System.out.println(mapped4);
       
       List<Employee> empList = Arrays.asList(
               new Employee("Amit", "IT", 50000),
               new Employee("Ravi", "HR", 40000),
               new Employee("Kiran", "IT", 55000),
               new Employee("Sita", "Finance", 60000),
               new Employee("Raj", "Finance", 65000)
           );
       
       List<String> name = empList.stream().filter(a->a.getDept().equalsIgnoreCase("it"))
    	        .map(emp -> emp.name)
    	        .collect(Collectors.toList());
       System.out.println(name);
       
       List<Integer> salaries = List.of(10000, 20000, 30000);

       List<Integer> updated = salaries.stream()
               .map(sal -> sal + (sal * 10 / 100))
               .collect(Collectors.toList());

       System.out.println(updated);
       
       List<String> numbers = List.of("10", "21", "30","43");
       
       List<String> n1 = numbers.stream().map(Integer::parseInt).filter(x-> x%2==0).map(String::valueOf).collect(Collectors.toList());
       System.out.println(n1);
       
       List<Integer> nums = List.of(1, 2, 3, 4);

       List<String> result = nums.stream()
               .map(n -> (n % 2 == 0) ? n + " Even" : n + " Odd")
               .collect(Collectors.toList());
       
       System.out.println(result);
      
	}

}

@FunctionalInterface
interface MyInt {
	
	String trasform(String word);
}