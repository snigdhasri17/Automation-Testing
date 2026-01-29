
public interface PMGinter {
	void meth();
	void dis();
	
default void df() {
	System.out.println("default void meth printing ");
};

}
class inter implements PMGinter{
	public void meth(){
		System.out.println("the implemention void printing here.");
		
	}
	public void dis()
	{
		System.out.println("fhghtf");
	}
	public static void main(String[] args) {
		inter obj = new inter();
		obj.df();
		obj.meth();
		obj.dis();
		
	}
}
