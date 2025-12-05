package com.rakesh.selfstudy.SelfStudy.java8.stream;

import java.util.Arrays;
import java.util.List;

public class TestJava8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<String> num = Arrays.asList("1","10","3","7","4","3","5");
		
		//1,3,5,7
		
		
		List<String> x = num.stream().mapToInt(Integer::parseInt).filter(x1-> x1%2!=0).mapToObj(String::valueOf).toList();
		System.out.println(x);
		

	}

}
