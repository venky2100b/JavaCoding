package core;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AnagramList {

	public static void main(String[] args) {
		List<String> list = Arrays.asList("eat","ate","ram","mar","eta","don");
		
		Map<String,List<String>> map=new HashMap();
		
		for(String word:list) {
			char[] ch=word.toCharArray();
			Arrays.sort(ch);
			
			String key= new String(ch);
			if(!map.containsKey(key)) {
				map.put(key, new ArrayList());
			}
			map.get(key).add(word);
			
		}
		for(Map.Entry data:map.entrySet()) {
			System.out.println(data);
			
		}
		map.clear();
		for(String arg:list) {
			
			char[] ch=arg.toCharArray();
			Arrays.sort(ch);
			String key=new String(ch);
			
			if(!map.containsKey(key)) {
				map.put(key, new ArrayList());
			}
			map.get(key).add(arg);
						
		}
		System.out.println(map);

				
				
	}

}
