package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class PeekTest {
	public static void main(String[] args) {
	 	List<Integer> list = Arrays.asList(1,2,4,3);
	 	list.stream().
	 				  map(s->s*s).peek(System.out::println).
	 				  collect(Collectors.toList());
	}
}
