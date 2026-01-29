package sampoops;

public abstract class PMGabstract{
	abstract void meth() ;
	abstract void meth2();

}
class children extends PMGabstract{

	@Override
	void meth() {
		// TODO Auto-generated method stub
		System.out.println("The child from abstract got extraced");
		
	}
	void meth2() {
		System.out.println("casdca");
	}
	
}

class secchild extends children{
	
	void meth1() {
		System.out.println("the Second child from abstract got extened");
	}
	
	public static void main(String[] args) {
		 secchild obj=new secchild();
		obj.meth();
		obj.meth1();
		obj.meth2();

		
		//PMGabstract obj1 = new secchild();
		//obj1.meth();
	
		
	}
}

 