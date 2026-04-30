package streams;

import java.util.Arrays;
import java.util.List;

public class MapTest {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("ram","sampath","james");
		
		list.stream().map(String::toUpperCase).forEach(System.out::println);
		
	}

}
