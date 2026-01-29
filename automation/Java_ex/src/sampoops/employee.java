package sampoops;

public class employee{
	int sal;
	employee (int sal){
		this.sal=sal;
	}
	public static void main(String[] args) {
		Manager obj = new Manager(10000,1200);
		obj.tot();
	}
	
}
class Manager extends employee{
	int bonus;
	Manager(int sal,int bonus){
		super(sal);
		this.bonus=bonus;	
	}
	void tot() {
		System.out.println("the total salary and bonus was: ");
		int total = sal + bonus;
		System.out.println("the tot is : "+total);
	}
	
	
	
}