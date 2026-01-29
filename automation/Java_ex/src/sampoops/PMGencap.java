package sampoops;

/*public class PMGencap {
	private String name;
public  String getname() {
	return name;
	
}
public void setName(String nwname) {
	this.name=nwname;
}
}
class encap{
public static void main(String[] args) {
	PMGencap obj = new PMGencap();
	obj.setName("Sowmya");
	String vname =obj.getname();
	System.out.println(vname);
}
}
*/

public class Employee{
	private String name;
	private float sal;
	Employee(String name,float sal){
		this.name=name;
		setdata(sal);
	}
	void setdata(float sal){
		if (sal>1000) {
			this.sal=sal;
		}
		else {
			System.out.println("invalid");
		}	
	}

	void dispaly() {
		System.out.println("Account holder name: " +name);
		System.out.println("the valid bal in ac: "+sal);
	}
}
class demo{
	public static void main(String[] args) {
		Employee obj = new Employee("Sowmya",1500);
		obj.display();
	}
	
}






























	


