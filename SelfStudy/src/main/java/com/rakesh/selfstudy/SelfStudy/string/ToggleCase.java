package com.rakesh.selfstudy.SelfStudy.string;

import java.util.Scanner;

public class ToggleCase {

	public static void main(String[] args) {
		
		System.out.println("Enter the   word");
		Scanner scan = new Scanner(System.in);
		String  word= scan.nextLine();
		converttoTogglecase(word);
	}

	private static void converttoTogglecase(String word) {
		
        char [] wc = word.toCharArray();
        String wrd="";
        for(char ch : wc)
        {
          int acno = (int) ch;
         
    
          if(acno>=65  && acno <=90)
          {
              acno= acno+32; 
              wrd= wrd+""+(char) acno;
          }
          else if(acno>=97  && acno <=122)
          {
        	   acno= acno-32; 
               wrd= wrd+""+(char) acno;
          }
          
        }
        
        System.out.println(wrd);
}
}
