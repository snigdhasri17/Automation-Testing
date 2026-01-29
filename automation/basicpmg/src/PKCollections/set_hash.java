package PKCollections;

import java.util.HashSet;
import java.util.Iterator;

public class set_hash {
	public static void main(String[]args) {
		HashSet<String> ch = new < String> HashSet();
	ch.add("Sowmya");
	ch.add("Pokuri");
	ch.add("null");
	System.out.println("the Hashset was displaying the elements: "+ch);
	System.out.println("remove the element from ch :"+ch.remove("null"));
	System.out.println("check the ch is it emp " +ch.isEmpty());
	System.out.println("check the size of ch: "+ch.size());
	
	//1.traverse:
	for(String out : ch) {
		System.out.println(out);
	}
	
//2.traverse:
	Iterator<String> ob = ch.iterator();
	while(ob.hasNext()) 
		System.out.println(ob.next());
		
//Advance Lambda
	ch.forEach(i->System.out.println(i));

	}
	
	
}
