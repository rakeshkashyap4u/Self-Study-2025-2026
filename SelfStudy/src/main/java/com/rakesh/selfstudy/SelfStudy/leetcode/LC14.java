package com.rakesh.selfstudy.SelfStudy.leetcode;

public class LC14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Input: strs = ["flower","flow","flight"]
	 //	Output: "fl"
		String [] strs = {"flower","flow","flight"};
	//	System.out.println(getit(strs));
		
		

}
	
	
	static String getLongestCommonPrefix(String[] strs) {
	    if (strs == null || strs.length == 0) return "";

	    for (int i = 0; i < strs[0].length(); i++) {
	        char c = strs[0].charAt(i);
	        for (int j = 1; j < strs.length; j++) {
	            if (i >= strs[j].length() || strs[j].charAt(i) != c) {
	                return strs[0].substring(0, i);
	            }
	        }
	    }
	    return strs[0];
	}
}


	
	