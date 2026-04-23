//hashmap is an implemented class of map interface which is present
//in java.util package
//hashmap= stores the data in key value pair
//each KeyValue pair is known as an Entry....
//HashMap can contains duplicate values
//HAshMap can not contains duplicate keys
//If we make duplicate key it will remove existing Record
//no insertion order is followed
//HashMap can contains any no of null values
//HashMap can contains only one null key
//what is the internal working of HashMap
/* map.put("Aadi","Java Trainer");
 */
package collections;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Set;
public class HashMap1 {
public static void main(String[] args) {
HashMap<String,String>map=new HashMap<String,String>();
map.put("Aadi","Java Trainer");//1st entry
map.put("Aakansha","Student");//2nd entry
map.put("sakshi","Teacher");//3rd Entry
map.put("sakshi","Student");//4th Entry
map.put("Manali","Student");//5th Entry
map.put("Madhuri","Teacher");//6th Entry
map.put("Rohit", null);
map.put(null, "Engineer");
System.out.println(map);
System.out.println(map.size());
System.out.println(map.keySet());//to get all keys only 
System.out.println(map.values());//to get all values only
System.out.println(map.isEmpty());//checks Weather the map s empty or not
//map.clear();//to remove all the elements or all entries from the map
System.out.println(map);
System.out.println(map.isEmpty());
System.out.println(map.get("Aadi"));//by giving key we can get its value
//System.out.println(map.remove("Aadi"));
System.out.println(map);
map.replace("Aakansha", "Software Engineer");
System.out.println(map);
System.out.println(map.containsKey("Aadi"));
System.out.println(map.containsValue("Java Trainer"));
System.out.println("====================");
//Set<Entry<String,String>>entry=map.entrySet();
Set<Entry<String, String>> entrySet = map.entrySet();
//alt+shift+l to get above line
//this is the way to iterate the given data
for(Entry<String,String>data:entrySet)
{
	System.out.print(data.getKey()+"  = ");
	System.out.println(data.getValue());
}
System.out.println("======================");
HashMap<Integer,String>map2=new HashMap<Integer,String>();
map2.put(1, "anjali");
map2.put(2,"aniket");
map2.put(3,"aditya");
map2.put(4,"sahil");
System.out.println(map2);

}
}
