package com.rakesh.selfstudy.SelfStudy.dsa;

import java.util.Arrays;

public class Study1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int [] arrys= {1,4,30,20};
		change(arrys);
		System.out.println(Arrays.toString(arrys));
	}
	
	static void change(int [] numlst)
	{
		numlst[0]=100;
	}

}
