package com.rakesh.selfstudy.SelfStudy.java8.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;


public class MislenousCode {
	
	public static void main(String[] args) {
		
		String[] num = {"6","10","4","3","2","10","7","9","8","2","4"};
		
		List<String> sorteddistinctevennum = Arrays.asList(num).stream()
				.mapToInt(Integer:: parseInt)
				.filter(n-> n%2==0)
				.distinct()
				.sorted()
				.mapToObj(String:: valueOf)
				.collect(Collectors.toList());
		System.out.println(sorteddistinctevennum);
		
		List<String> finalnum = Arrays.asList(num).stream()
				.mapToInt(Integer:: parseInt)
				.map(n-> n%2==0 ? n*n : n)
				.distinct()
				.sorted()
				.mapToObj(String:: valueOf)
				.collect(Collectors.toList());
		
	
		System.out.println(finalnum);
		
		List<Employee> emplist = Arrays.asList(new Employee("Vijay", "Admin","Delhi", 2000), new Employee("Raj","HR","Delhi",5000),new Employee("Amit","Admin","Mumbai",3000) ,new Employee("Suresh","HR","Bangalore",1000));
		
		
		
		Map<String, Map<String, Long>> doubleGrouped = emplist.stream().
				collect(Collectors.groupingBy(Employee :: getLocation,Collectors.groupingBy(Employee :: getDept , Collectors.counting())));
				
		Map<String,  Double> averagegrp = emplist.stream().collect(Collectors.groupingBy(Employee :: getDept, Collectors.averagingInt(Employee::getSalary)));
		
		System.out.println(averagegrp);
			
		System.out.println(doubleGrouped);
		
		
		List<String> names = Arrays.asList("Raj", "Amit", "Raj", "Vijay", "Amit", "Amit");

        Map<String, Long> nameCount = names.stream()
            .collect(Collectors.groupingBy(
                Function.identity(),      // group by the value itself
                Collectors.counting()     // count occurrences
            ));

        System.out.println(nameCount);
		
        String word = "functionalinterface";

        Map<Character, Long> charCount = word.chars()                     // IntStream of chars
            .mapToObj(c -> (char) c)                                      // convert int -> Character
            .collect(Collectors.groupingBy(
                Function.identity(),                                       // group by character itself
                Collectors.counting()                                      // count occurrences
            ));

        System.out.println(charCount);
    
	
	
	
	 List<List<Integer>> evenOdd = List.of(
	            IntStream.rangeClosed(1, 20).filter(n -> n % 2 == 0).boxed().toList(), // even
	            IntStream.rangeClosed(1, 20).filter(n -> n % 2 != 0).boxed().toList()  // odd
	        );

	        
		System.out.println(evenOdd);
	
	
	List<String> namelist = Arrays.asList("Ajay Kumar","Neha Kumari","Amit Kumar", "Pooja Kumari","Shekar Kumar","Rajji Kumari","Hemant Kumar");
	
	List<List<String>> namegrp = List.of(namelist.stream().filter(a->a.endsWith("i")).toList(),
			namelist.stream().filter(a->!a.endsWith("i")).toList());
	
	System.out.println(namegrp);
	
	 List<Character> disntincchr = word.chars()                     // IntStream of chars
    .mapToObj(c -> (char) c).distinct().toList();   
	 System.out.println(disntincchr);
	 
	 List<Character> duplicateChars = word.chars()
	            .mapToObj(c -> (char) c)
	            .collect(Collectors.groupingBy(c -> c, Collectors.counting())) // count occurrences
	            .entrySet().stream()
	            //.peek(System.out::println)
	            .filter(e -> e.getValue() > 1)                                 // keep only duplicates
	            .map(Map.Entry::getKey)
	            .toList();

	        System.out.println(duplicateChars);
	    
			
	 List<String> duplicatestring= Arrays.asList(num).stream().
			 collect(Collectors.groupingBy(x-> x, Collectors.counting())).entrySet().stream()
			 .filter(e->e.getValue()>1)
			 .map(Map.Entry:: getKey).toList();
	 
	 System.out.println(duplicatestring);
	 
	 
	  String str = "functionalinterface";

      String reversed = IntStream.range(0, str.length())       // 0 to len-1
          .mapToObj(i -> str.charAt(str.length() - 1 - i))     // pick chars from end
          .map(String::valueOf)                                // convert char → String
          .collect(Collectors.joining());                      // join back into a String

      System.out.println(reversed);
}

}
