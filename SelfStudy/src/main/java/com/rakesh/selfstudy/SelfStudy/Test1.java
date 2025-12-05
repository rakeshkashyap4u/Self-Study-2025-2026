package com.rakesh.selfstudy.SelfStudy;

import java.util.ArrayList;
import java.util.Arrays;

public class Test1 {

	public static void main(String[] args) {
		int n=10;
		int m=30;
		check(n,m);
		String[] tble = solve(5,3);
		int [] op = {10, 4, 2, 23, 99};
		int[] numbr = solveprime(10);
		System.out.println(Arrays.toString(numbr));
		
		String wrd = "Hello World";
		char c= 'l';
		String p= "race a car";
		//String p= "A man, a plan, a canal: Panama";
		if(check(p))
				{
			  System.out.println(" a palindrom");
				}
		else
		{
			System.out.println("not  a palindrom");
		}
		
		
	//	System.out.println(solve(op));
	//	System.out.println(solveit(wrd, c));
		}

		
	
			  static String[] check(int n, int m){
				     
			      int ind=0;
			      ArrayList<String> list = new ArrayList<>();
			for (int no = n; no <= m; no++) 
					{
						
						boolean isPrime = true;
						for (int j = 2; j * j <= no; j++) {
							if (no % j == 0) {

								isPrime = false;
								break;
							}

						}

						if (isPrime) {
							
							if(!String.valueOf(no).contains("3"))
							{
							
						list.add(String.valueOf(no))   ;
						  ind++;
							}
							
						}

					}
			  String[] pmstr = list.toArray(new String[0]);
	                
	                if(pmstr.length==0)
	                {
	                  System.out.println("No valid primes found");
	                }
	                else
	                {
	                	 System.out.println(Arrays.toString(pmstr));
	                }
	              
			
			return pmstr;
			}
			  
			  
			  static String[] solve(int n, int m){
				     
			      ArrayList<String> list = new ArrayList<>();

			     for(int i=1; i<=m ;i++)
			     {
			          if(((n*i)%2==0 ) && (n*i)%4==0)
			          {
			               list.add(n+" x "+i+"="+(n*i));
			          }
			     }

			      String[] pmstr = list.toArray(new String[0]);
			      
			      if (list.isEmpty()) {
			            return new String[]{"No valid primes found."};
			        }
			      
			      return pmstr;
			        
			    }
			  
			
			  static int solve(int[]  input){

				     int maxno= Integer.MIN_VALUE;

				     for(int i=0; i<=input.length-1;i++)
				     {
				       if(input[i] > maxno )
				       {
				          maxno= input[i];
				       }
				     }

				     return maxno;
				        
				    }
			  
			  
			  static int solveit(String word,char c) {
				  
				  char [] ch = word.toCharArray();
				  
				  int cnt=0;
				  
				 
				  for(char chrs : ch)
				  {
					  if(chrs==c)
					  {
						    cnt++;
					  }
				  }
				  
				  
				  
				return cnt;

			      
					
			    }
			  
			  
			  static  int [] solveprime(int input) {

				  ArrayList<Integer> list= new ArrayList<>();
				  for (int no = 2; no <= input; no++)
					{
					
						boolean isPrime = true;
						for (int j = 2; j * j <= no; j++) {
							if (no % j == 0) {

								isPrime = false;
								break;
							}

						}

						if (isPrime) {
						//	System.out.println(no);
							list.add(no);
						}

					}
				  
				  int [] nums = new int[list.size()];
				int indx=0;
				  for( Integer num :list)
				  {
					  nums[indx]= num;
					  indx++;
				  }
				  
				  return nums;

				}
			  
			  
			  static boolean check(String s){
				  
				
				  s= s.replaceAll("[^a-zA-Z0-9]", "");
				  
			
				  
			    String [] str = s.split("");
			    System.out.println(" size is"+str.length);
			    
			    int j= str.length-1;
			    
			 for(int i=0;i <=str.length-1 ;i++)
			 {
				 
				 if(str[i].equalsIgnoreCase(str[j]))
				 {
					  j--;
				 }
				 else
				 {
					return false; 
				 }
			 }
				  
				  
				  return true;
					
			    }
	
}
	

	
	
	

