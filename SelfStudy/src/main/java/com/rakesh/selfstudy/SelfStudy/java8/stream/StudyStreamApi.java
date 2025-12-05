package com.rakesh.selfstudy.SelfStudy.java8.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class StudyStreamApi {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     	List<String> words = Arrays.asList("rak","ank","nik","krish","rick");
     	
     	
        System.out.println("Any match check any match as per requirement");
		
		boolean anymatch = words.stream().anyMatch(s-> s.startsWith("a"));
		
		System.out.println(anymatch);
		
        System.out.println("All match check any match as per requirement");
		
		boolean allmatch = words.stream().allMatch(s-> s.length()>3);
		
		System.out.println(allmatch);
		
		System.out.println("None match check none match as per requirement");
		
        boolean nonematch = words.stream().noneMatch(s-> s.length()>6);
		
		System.out.println(nonematch);
		
		
		System.out.println("findany");
		
		// Sequential Stream
		Optional<String> result1 = words.stream().findFirst();
		Optional<String> result2 = words.stream().findAny();
		
		

		// Parallel Stream
		Optional<String> result3 = words.parallelStream().findFirst();
		Optional<String> result4 = words.parallelStream().findAny();

		System.out.println("Sequential findFirst: " + result1.orElse("None"));
		System.out.println("Sequential findAny: " + result2.orElse("None"));
		System.out.println("Parallel findFirst: " + result3.orElse("None"));
		System.out.println("Parallel findAny: " + result4.orElse("None"));
        
		
		//Make  string uppper case
		System.out.println("string in uppper case ");
		
		words.stream().map(s->s.toUpperCase()).forEach(System.out::println);
		
		//Make First character uppper case
		System.out.println("First character uppper case");
		
		words.stream().map(s-> s.substring(0, 1).toUpperCase()+s.substring(1)).forEach(System.out::println);
		
		
		
		
		
		
		
		
		
	}

}
