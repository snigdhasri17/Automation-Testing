package basicpmg;
import java.util.Scanner;

public class Arr_Scanner {
	void array() {
		Scanner sc = new Scanner(System.in);
		int[] array =new int[5];
		System.out.println("enter the 5 numbers: " );
		for(int i=0;i<array.length;i++) {
			array[i] = sc.nextInt();
			
		}
		int max = array[0];
		int min = array[0];
		
		for(int i=1; i<array.length; i++) {
			if(array[i]>max) {
				max=array[i];
			}
			if(array[i]<min) {
				//System.out.println("the min element is: " +(min=array[i]));
				min=array[i];
			}
			
			
		}
		System.out.println("the min value is : "+max);
		System.out.println("the min value is : "+min);
		
		
	}
	public static void main(String[] args) {
		Arr_Scanner obj = new Arr_Scanner();
		obj.array();
	}

}
