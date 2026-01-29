package Question_1;

public class em_designations {
	String em_name;
	String desigination;
	double em_sal;
	em_designations(double em_sal,String em_name,String desigination){
		this.em_name=em_name;
		this.em_sal=em_sal;
		this.desigination=desigination;
	}
	public static void main(String[] args) {
		smart obj = new smart(15000.0,"Sowmya","Smart");
		smart obj1 = new smart(2000,"Pokuri","tester");
		smart obj2 = new smart (2500,"snigdha","developer");
		obj.meth();
		obj1.meth();
		obj2.meth();
	}
}
class smart extends em_designations {
	smart(double em_sal,String em_name,String desigination){
		super(em_sal,em_name,desigination);
	}
	
	void meth () {
		System.out.println("the em name is " +em_sal);
		System.out.println("the sal of :" +em_name);
		System.out.println("the desigination: " +desigination);
		System.out.println("-------------------");
	}
	
}



