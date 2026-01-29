public interface Lambda_inter {
int operation(int a, int b);
}
 class callambda implements Lambda_inter{
	public int operateBinary(int a, int b, Lambda_inter op) {
		return op.operation(a, b);
	}
	public static void main(String[] args) {
		callambda obj = new callambda();
		Lambda_inter  add = (a,b)-> a+b;
		Lambda_inter subtraction = (a,b)-> a-b;
		System.out.println("34+2"+obj. operateBinary(34,2,add));
		System.out.println("34-2"+obj. operateBinary(34,2,subtraction));
	}
}