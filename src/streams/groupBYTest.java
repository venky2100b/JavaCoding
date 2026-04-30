package streams;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
public class groupBYTest {

	public static void main(String[] args) {
		List<Integer> list = List.of(1,2,34,3,56,2,3);
		Map<Integer,Long> groupList= list.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		System.out.println(groupList);
		for(Map.Entry entry:groupList.entrySet()){
			if(Objects.equals(entry.getValue(),1L)){
				System.out.println(entry.getKey());
			}
		}

	}

}
