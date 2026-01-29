package sampoops;

public class PMGsuper {
	void method() {
		System.out.println("The family went out");
	}

}

class child extends PMGsuper {
	
	void method() {
		super.method();
		System.out.println("the child went alone with them");
	}
	public static void main(String[] args) {
		child obj = new child();
		obj.method();
		//obj.method();
		
	}
}
