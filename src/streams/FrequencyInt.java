package streams;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FrequencyInt {
	public static void main(String[] args) throws Exception {
		List<Integer> list = Arrays.asList(1,2,3,3,5,5,3);
		List<Integer> list2= list.stream().filter(n-> Collections.frequency(list,n)==1).collect(Collectors.toList());
		System.out.println(list2);

		Map<Integer,Long>  map= list.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

		for(Map.Entry mapVal : map.entrySet())
		{  
			if(Objects.equals(mapVal.getValue(),1L)) {
				
				System.out.println("object Compare:"+mapVal.getKey().toString());

			}
			//
			if(String.valueOf(mapVal.getValue()).equals("1")) {
				System.out.println("String value compare:"+mapVal.getKey());
			}
		}
		
		//another way
		map.entrySet().stream().filter(n->Long.valueOf(1).equals(n.getValue())).forEach(entry->System.out.println(entry.getKey()));

		//with String compare
		
		System.out.println(list.stream().filter(n->Collections.frequency(list, n)==1).collect(Collectors.toList()));
		System.out.println(list.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting())));
	}
}
