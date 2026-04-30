package streams;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class FrequencyInt {
	public static void main(String[] args) throws Exception {
		List<Integer> list = Arrays.asList(1,2,3,3,5,5);
		List<Integer> list2 = list.stream().filter(n->Collections.frequency(list, n)==1).collect(Collectors.toList());
		System.out.println(list2);
	}
}
