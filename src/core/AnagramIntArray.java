package core;

import java.util.Arrays;

public class AnagramIntArray {
	public static void main(String[] args) {
		String str1="ate";
		String str2 = "eta";
		boolean flag  = anagram(str1,str2);
		boolean anagramWithSort  = anagramWithSort(str1,str2);

		System.out.println(anagramWithSort);
	
	}
	
	public static boolean anagramWithSort(String str1,String str2) {
		
		char[] ch=str1.toCharArray();
		char[] ch2 = str2.toCharArray();
		
	    Arrays.sort(ch);
		Arrays.sort(ch2);
		
		return Arrays.equals(ch, ch2);
		
		/*
		 * if(!new String(ch).equals(new String(ch2))) {
		 * 
		 * System.out.println("not anagram"); return false; } else {
		 * 
		 * System.out.println("anagram"); return true; }
		 */
	}
	
	public static boolean anagram(String str1,String str2) {
		int[] arr=new int[250];
		for(int i =0;i<str1.length();i++) {
			if(str1.length()!=str2.length())
				return false;
			
			arr[str1.charAt(i)]++;
			arr[str2.charAt(i)]--;
		}
		for(int val:arr) {
			if(val!=0)
				return false;
		}
		return true;
	}
}
