package PKCollections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.Map.Entry;

public class coll_hashmap {
public static void main(String[] args) {
	HashMap<Integer, String> hm = new <Integer,String> HashMap();
	hm.put(17, "BOD");
	hm.put(8, "DOB");
	hm.put(205, "OBD");
	System.out.println("Hash map is: " +hm);
	System.out.println("Hash map is: " +hm.get(2));
	
	
	Set se=  hm.entrySet();
	Iterator i =se.iterator();
		
	while(i.hasNext()) {
		System.out.println(i.next());
	}
	System.out.println("Second traverse method");
	for(Entry <Integer, String> entry:hm . entrySet()) {
		System.out.println(entry.getKey());
		System.out.println(entry.getValue());
	}
	
}
}
