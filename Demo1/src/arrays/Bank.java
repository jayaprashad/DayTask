package arrays;

public class Bank {
	int amount =2000;
	void balance() {
		System.out.println("Acount balance is "+ amount);
	}
	void withdraw(int amount ) {
		if(amount>this.amount) {
		System.out.println(" insuffience balance");
		return;
	    }
		this.amount -= amount;
	}
	void deposite(int amount){
		this.amount+=amount;
		System.out.println("deposite amount");
	}
	public static void main(String[] args) {
	Bank b1=new Bank();
	b1.balance();
	b1.withdraw(500);
	b1.balance();
	b1.deposite(10000);
	b1.balance();
}
}
