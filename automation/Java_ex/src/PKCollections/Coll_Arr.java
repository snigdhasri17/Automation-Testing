package PKCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Coll_Arr {
	
	public static void main(String[] args) {
		List l=new ArrayList();
		l.add("Sowmya");
		l.add(34);
		System.out.println(l.get(0));
		System.out.println(l.get(1));
	List<Integer> l1 = new <Integer> ArrayList();
	l1 . add(100);
	l1.add(54);
	l1.add(20);
	l1.add(89);
	
	
	for(int i =0;i<l1.size();i++) {
		System.out.println(l1.get(i));
	}

	for (Integer n:l1) {
		System.out.println(n);
	}
	
	List l3 = new ArrayList();
	l3.add(20);
	l3.add("bowmya anigdha");
	l3.add(50);
	l3.add("ri");
/*for (object m:l3) {
	System.out.println(m);
}*/

	
	for(int j=0;j<l3.size();j++) {
		System.out.println(l3.get(j));
	}
	
	System.out.println("Before sorting of l1: "+l1);
	System.out.println("Before sorting of l3: "+l3);
	Collections.sort(l1);
	System.out.println("After Sorthing of l1: "+l1);
	System.out.println("After Sorthing of l3: "+l3);
	System.out. println("before descending order: " +l1);
	Collections.sort(l1,Collections.reverseOrder());
	System.out.println("After sorting :" +l1);
	} 


}
