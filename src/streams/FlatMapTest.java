package streams;

import java.util.Arrays;
import java.util.List;

public class FlatMapTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<List<Integer>> list =Arrays.asList(
				Arrays.asList(1,2),
				Arrays.asList(3,4),
				Arrays.asList(5,6)
				);
		list.stream().flatMap(flat->flat.stream()).forEach(System.out::println);
		
	}

}
