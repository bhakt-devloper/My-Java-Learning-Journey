package Collection_framework;

import java.util.*;

public class Map_Interface {
    static void main(String[] args) {
        Map<String, String> map = new HashMap<>();
        map.put("in", "India");
        map.put("en", "England");
        map.put("us", "United States");
        System.out.println(map);

        Map<String, String> map2 = new HashMap<>();
        map2.put("br", "Brazil");
        System.out.println("before: "+map2);
        map2.putAll(map);
        System.out.println("after: "+map2);
        map2.remove("en");
        System.out.println(map2);
        System.out.println(map2.size());
        //map2.clear();
        //System.out.println(map2);

        map2.putIfAbsent("in", "India3");
        System.out.println(map2);
        map2.putIfAbsent("is", "India3");
        System.out.println(map2);
        System.out.println(map2.get("br"));

        System.out.println(map2.getOrDefault("us", "None"));
        System.out.println(map2.getOrDefault("usa", "America"));
        System.out.println(map2.containsKey("in"));
        System.out.println(map2.containsValue("India"));
        System.out.println(map2.containsKey("Am"));
        System.out.println(map2.containsValue("America"));

        System.out.println(map2);
        map2.replace("is", "Island");
        System.out.println(map2);

        Set<String> keys = map2.keySet();
        System.out.println(keys);

        Collection<String> values = map2.values();
        System.out.println(values);

        //get all the entries from map
        Set<Map.Entry<String, String>> entries = map2.entrySet();
        System.out.println("Printing Entries: "+entries);

        Map<Integer,String> table= new HashMap<>();
        table.put(1,"One");
        table.put(2,"Two");
        table.put(3,"Three");
        for(Map.Entry<Integer, String> entry:table.entrySet()){
            System.out.println("Key: "+entry.getKey()+", Value: "+entry.getValue());
        }
        //hum hashmap ki jagah linkedhashmap treemap bi rakh sakte hai koi dhikath nahi
    }
}
