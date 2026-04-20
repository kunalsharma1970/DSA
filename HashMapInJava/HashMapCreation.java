import java.util.*;
public class HashMapCreation{
    public static void main(String[] args) {

        // Hashmap creation->
        HashMap<String,Integer>map=new HashMap<>();

        // Insertion in Hashmap->
        map.put("India",200);
        map.put("china",400);
        map.put("America",500);
        System.out.println(map);

        // Searching in Hashmap->
        System.out.println(map.containsKey("India"));
        System.out.println(map.get("china"));

    }
}