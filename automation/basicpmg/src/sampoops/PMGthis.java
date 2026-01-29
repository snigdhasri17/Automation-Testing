package sampoops;

public class PMGthis {
	int x,y;
	PMGthis(int x,int y){
		this.x=x;
		//x=x+5;
		this.y=y;
		System.out.println("the x value is: "+x+" the y value is :"+y);
	}
	void loc() {
		int x =23;
		int y= 32;
		System.out.println("The local variables of x value is "+x+" the y value is:"+y);
	}
	public static void main(String[] args) {
		PMGthis obj = new PMGthis(12,24);
		obj.loc();
		
	}
	
	
	}


