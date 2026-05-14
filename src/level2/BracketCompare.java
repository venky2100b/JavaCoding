package level2;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class BracketCompare {

	public static void main(String[] args) {

	 List<Integer> list =Arrays.asList(1,4,6,2);
	 
	//System.out.println(list.stream().filter(s->s%2==0).collect(Collectors.toList()));
	 
	 List<String> list2=Arrays.asList("array","sampleTest","rama");
	//System.out.println(list2.stream().sorted(Comparator.comparing(s->((String) s).length())).collect(Collectors.toList()));
	System.out.println(list2.stream().sorted(Comparator.comparingInt(String::length).reversed()).collect(Collectors.toList()));
      
	list2.stream().sorted(Comparator.comparing(String::length).reversed()).collect(Collectors.toList());
	 
	}
}
