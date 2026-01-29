package basicpmg;

public class Recurpmg {
	public int factorial(int n) {
		if(n<1) {
			return n * factorial(n-1);
		}
		else
		{
			return 1;
		}
			
	}
	public static void main(String[] args) {
		Recurpmg obj = new Recurpmg();
		
		System.out.println(obj.factorial(4));
	}

}
