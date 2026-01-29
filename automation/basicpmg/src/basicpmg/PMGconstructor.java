package basicpmg;

public class PMGconstructor {
int x;
	PMGconstructor(int y) 
	{ 
		this.x=y;
	System.out.println("the value of y is : "+y);
}
	
	void conmeth(int x) {
		System.out.println("The value is "+x+ " is printed");
	}
	public static void main(String[]args) {
		PMGconstructor obj = new PMGconstructor(21);
		obj.conmeth(23);
		
	
	}
}









