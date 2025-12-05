package com.rakesh.selfstudy.SelfStudy.numberpatternpractise;

public class NumberDecreasingPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		drawIt(10);
	}

	private static void drawIt(int n) {
		
		
       
    

        for(int i = 1; i <= n; i++) {
            for(int j = n - i + 1; j >= 1; j--) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
	
	
}
}
