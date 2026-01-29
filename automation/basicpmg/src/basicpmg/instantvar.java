package basicpmg;

public class instantvar {
	int var = 23;
	public void display() {
		System.out.println("varable is " +var);
	}
	
	public void add() {
		System.out.println(++var);
	}
	
	public static void main(String[]args) {
		instantvar OBJ = new instantvar();
		OBJ.display();
		OBJ.add();
	}

}
