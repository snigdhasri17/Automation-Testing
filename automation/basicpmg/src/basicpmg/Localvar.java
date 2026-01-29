package basicpmg;

public class Localvar {
	public void meth() {
		int num = 2;
		num = num + 2;
		System.out.println("Number is " +num);
	}
public static void main(String[]args)
{
	Localvar OBJ = new Localvar();
	OBJ.meth();
	
}
}
