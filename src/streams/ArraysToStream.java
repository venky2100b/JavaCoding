package streams;

import java.util.*;
import java.util.stream.*;
 
public class ArraysToStream {

	public static void main(String[] args) {
		
		int[] arr= {3,2,5,2,1};
		Integer[] obj={3,2,5,2,1};
		
		IntStream str=Arrays.stream(arr);
		str.forEach(System.out::println);
		
		final Stream<Integer> objstream = Stream.of(obj);
		objstream.forEach(System.out::println);
	}

}
