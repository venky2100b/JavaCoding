package streams;

import java.util.Arrays;
import java.util.List;

public class ReduceTest {

	public static void main(String[] args) {
		List<Integer> list =Arrays.asList(1,3,5);
		
		int tot = list.stream().reduce(1,(x,y) -> x*y);
		System.out.println(tot);
		
		System.out.println(list.stream().reduce((x,y)->x+y).get());

	}

}
