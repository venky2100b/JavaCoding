package streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class FilterTest {

	public static void main(String[] args) {
		List<Integer> list =Arrays.asList(1,3,5,3,2);
		List<Integer> list2 =Arrays.asList(1,3,5);

		//list.stream().filter(s->s.equals(2)).forEach(System.out::println);
		list.stream().mapToInt(s->s).max().ifPresent(System.out::println);;
		//list2.stream().sorted(Comparator.reverseOrder()).forEach(System.err::println);

	}

}
