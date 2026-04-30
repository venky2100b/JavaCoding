package core;

import java.util.HashSet;
import java.util.Set;

public class LongestSequencNumber {

	public static void main(String[] args) throws Exception{
	      int[] arr={300,200,979,969,45,46,47,48,1,3,2,4,5,7,6};
	      System.out.println("Longest streak:"+seq(arr));
	    }
	    public static int seq(int arr[]){
	        Set<Integer> set=new HashSet();
	        int longestStreak=0; 
	        
	        for(int val:arr){
	         set.add(val);   
	        }
	        for(int val:set){
	            if(!set.contains(val-1)){
 	               int currentNum = val;
	                int count =1;
	                while(set.contains(currentNum+1)){
	                    count++;
	                    currentNum=currentNum+1;
 	                }
	                 longestStreak = Math.max(longestStreak,count);
	            }
	        }
	        return longestStreak;
	    }
}
