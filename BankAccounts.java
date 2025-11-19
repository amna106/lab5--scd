package lab5;
public class BankAccounts {
			private int balance =50000;
			public synchronized void withdraw(String name, double amount) {
				if(balance >= amount) {
					System.out.println(name + " is withdrawing " + amount);
					balance -= amount;
					System.out.println("REMAINING BALANCE: " + balance);
				}else {
					System.out.println("INSUFFICIENT BALANCE FOR::" + name);		}}
		}
		class UserThread extends Thread{
			private BankAccounts bankAcc;
			private String name;
			private double amount;
			public UserThread(BankAccounts bankAcc, String name, double amount) {
				this.bankAcc = bankAcc;
				this.name = name;
				this.amount = amount;
			}
			 public void run(){
				bankAcc.withdraw(name , amount);}}
		


