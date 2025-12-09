
import java.util.HashMap;
import java.util.Map;
import java.util.Set;


public class HashMapDemo {
  public static void main(String[] args) {
    // Create a HashMap with Integer keys and String values
    HashMap<Integer, String> map = new HashMap<>();

    // INSERT key-value pairs using put()
    map.put(1, "Alice");
    map.put(2, "Bob");
    map.put(3, "Charlie");

    // Access value by key
    System.out.println(map.get(2));  // Output: Bob

    // Check if a key exists
    System.out.println(map.containsKey(3)); // true

    // Remove a key-value pair
    map.remove(1);

    // Print the entire map
    System.out.println(map);

    //set:-> Kind of list

    // Set<Integer> keys = map.keySet();
    for (Integer key : map.keySet()) {
      System.out.println(key + " : " + map.get(key));
  }

  System.out.println("\nIterating over entries:");
  // Iterating over entries
  Set<Map.Entry<Integer, String>> entries = map.entrySet();
  for (Map.Entry<Integer, String> entry : entries) {
      System.out.println(entry.getKey() + " : " + entry.getValue());
  }

  // map.remove(3);
  map.remove(map);
  System.out.println(map);
  }
}


//No order in hashmap

//key :-> always unique
//Unordered: Does not maintain any order of its elements.
// Allows null key and values : can have one null key and multiple null values.@interface

// Not Synchronized: Not thread-safe; require external Synchronization if used in a multi- threaded context.

// performance: Offers constant-time performance (o(1)) for basic operations like get and put, assuming the hash function disperses elements properly.


//Design HashSet


