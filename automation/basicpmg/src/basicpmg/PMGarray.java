package basicpmg;

public class PMGarray {
 int arr;
 PMGarray(int arr){
	 this.arr=arr;
	 System.out.println("The constructor of array is printing");
 }
 void arrmeth() {
	 for(int i=0;i<arr;i++) {
		 System.out.println("the array of the num is: "+i);
	 }
 }
	 public static void main(String[] args) {
		 PMGarray obj = new PMGarray(20);
		 obj.arrmeth();
 }
}
