package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class RangeTest {

	public static void main(String[] args) {

		IntStream.range(1, 5).forEach(System.out::print);
		IntStream.rangeClosed(1, 5).forEach(System.err::print);
		
		String[] list = {"ram","sampath","james"};
		

		IntStream.range(0, list.length).forEach(i->System.out.println("item-"+list[i]));
		
		IntStream.range(1, 4).forEach(System.out::println);// 4 is exclusive

	}

}
