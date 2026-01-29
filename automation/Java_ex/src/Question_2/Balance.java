package Question_2;

public class Balance{
private int balance;
Balance(int balance){
	this.balance=balance;
}
void deposit(int am) {
	if (am>0) {
		balance=balance+am;
		System.out.println("Balance" +am);
	}
	else {
		System.out.println("not sufficient amount.");
	}
}

void withdraw() {
	
}
void getbalance() {
	
}

}
