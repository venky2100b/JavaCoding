package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class RangeTest {

	public static void main(String[] args) {

		IntStream.range(1, 5).forEach(System.out::println);
		IntStream.rangeClosed(1, 5).forEach(System.out::println);
		
		String[] list = {"ram","sampath","james"};
		

		IntStream.range(0, list.length).forEach(i->System.out.println("item-"+list[i]));

	}

}
