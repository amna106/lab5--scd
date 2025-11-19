package lab5;
public class Account {
	public static void main(String[] args) {
				BankAccounts bankAcc = new BankAccounts();
				UserThread acc_holder1 = new UserThread(bankAcc, "Amna", 45000);
				UserThread acc_holder2 = new UserThread(bankAcc, "Maryam", 20000);
				acc_holder1.start();
				acc_holder2.start();}}
