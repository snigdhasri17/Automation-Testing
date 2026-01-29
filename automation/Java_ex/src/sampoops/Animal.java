package sampoops;

public class Animal {
	public void Na(){
		System.out.println("The name is: ");
}
}
class Dog extends Animal{
	public void Name() {
		System.out.println("VICKY");
	}
}

class cat extends Dog {
	public void Nam() {
		System.out.println("Meow");
	}

public static void main(String[] args) {
	Dog obj = new Dog ();
			obj.Na();
			obj.Name();

			cat obj1 = new cat();
			obj1.Nam();
			
}
	
}
	
	

