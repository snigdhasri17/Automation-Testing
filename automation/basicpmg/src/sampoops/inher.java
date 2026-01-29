package sampoops;

public class inher {
	float sal = 20000;
}
class Programmer extends inher{
	int bonus = 1500;
public static void main(String[] args) {
	Programmer p = new Programmer();
	System.out.println("the salary is: " +p.sal);
	System.out.println("the bonus is: " +p.bonus);
}
}
