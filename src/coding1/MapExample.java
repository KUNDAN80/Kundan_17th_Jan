package coding1;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class MapExample 
{ 
	 // Map<Integer, String> map = new HashMap<Integer, String>();
	 //static Map<Integer, String> map ;
	static Map<String, Integer> map  ;
	public static void main(String[] args) {
        // Creating a HashMap
		map= new HashMap<>();

        // Adding key-value pairs
		map.put("John", 25);
		map.put("Jane", 30);
		map.put("Jim", 35);
        
       System.out.println(map);
       
        // Accessing values
        System.out.println("Value for key 2: " + map.get(2));

        // Iterating through the map
        for (Entry<String, Integer> entry : map.entrySet()) {
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
        }

        // Checking if a key exists
        System.out.println("Contains key 1? " + map.containsKey(1));
    }
	
}
