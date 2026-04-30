package streams;

import java.util.Arrays;
import java.util.List;

public class FilterTest {

	public static void main(String[] args) {
		List<Integer> list =Arrays.asList(1,3,5,3,2);
		list.stream().filter(s->s.equals(2)).forEach(System.out::println);

	}

}
