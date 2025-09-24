package task3;

import java.util.Scanner;

class BankAccount{
	private double balance;
	
	public BankAccount(double initialBalance) {
		this.balance=initialBalance;
	}
    public void deposit(double amount) {
    	if(amount>0) {
    		balance+=amount;
    		System.out.println("successfully deposited amount"+amount);
    		
    	}else {
    		System.out.println("invalid deposit amount!!");
    		
    	}
    }
    public void withdraw(double amount) {
    	if (amount>0 && amount<=balance) {
    		balance-=amount;
    		System.out.println("Successfully withdraw amount"+amount);
    		
			
		}else if(amount>balance){
			System.out.println("Insufficient balance!!!!");
		}else {
			System.out.println("Invalid withdraw amount!!");
		}
    }
    public double checkBalance() {
    	return balance;
    }
}
class ATM{
	private BankAccount account;
	
	public ATM(BankAccount account) {
		this.account=account;
	}
	public void showMenu() {
		Scanner sc=new Scanner(System.in);
		int choice;
		
		do {
			System.out.println("\n=====ATM Menu====");
			System.out.println("1.check balance");
			System.out.println("2.Deposit");
			System.out.println("3.withdraw");
			choice=sc.nextInt();
			switch (choice) {
			case 1: 
				System.out.println("current balance:"+account.checkBalance());
				
				break;
			
		case 2: 
			System.out.println("enter deposit amount:");
			   double depositAmount=sc.nextDouble();
			   account.deposit(depositAmount);
			   break;
		case 3:
			System.out.println("enter withdrawl amount:");
			  double withdrawAmount=sc.nextDouble();
			  break;
		case 4:
			System.out.println("thanks using the ATM!");
			break;
		
			default:
				System.out.println("Invalid choice! try again.");
			}
		} while (choice!=4);
	}
}
public class ATMInterface {
      public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter initial balance:");
		
		double initialBalance=sc.nextDouble();
		
		BankAccount userAccount=new BankAccount(initialBalance);
		
		ATM atm=new ATM(userAccount);
		
		atm.showMenu();
		sc.close();
	}
}
