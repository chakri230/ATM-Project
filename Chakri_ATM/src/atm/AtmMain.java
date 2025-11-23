package atm;

import java.util.Scanner;
public class AtmMain {

	

	private static int status;

	public static void main(String[] args) {
		
		AtmOperationInterf ATMInterface = new AtmOperationImpl();
		
		int atmnumber = 223344;
		int atmpin = 2004;
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("welcome to ATM Machine!");
		System.out.print("enter atm number: ");
		int user_ATMNumber = scan.nextInt();
		
		System.out.print("enter pin: ");
		int user_ATMPin = scan.nextInt();
		
		if((atmnumber == user_ATMNumber) && (atmpin == user_ATMPin))
		{
			while(true)
			{
				System.out.println("1.View Available Balance\n2.Withdraw Amount\n3.Deposit amount\n4.View MiniStatement\n5.exit");
				System.out.println("enter choice :");
				int option = scan.nextInt();
				if(option == 1)
				{
					//View Available Balance
					ATMInterface.viewBalance();
				}
				else if(option == 2)
				{
					System.out.println("Enter amount to withdrawn");
					double withdrawAmount = scan.nextDouble();
					ATMInterface.withdrawAmount(withdrawAmount);
				}
				else if(option == 3)
				{
					System.out.println("Enter Amount to Deposit:");
					double depositAmount = scan.nextDouble(); //5000
					ATMInterface.depositAmount(depositAmount);
				}
				else if(option == 4)
				{
					ATMInterface.viewMiniStatement();
					// View MiniStatement
				}
				else if(option == 5)
				{
					System.out.println("Collect your ATM Card\n Thank you for choosing ATM Machine");
					System.exit(status);
				}
				else
				{
					System.out.println("Please enter correct choice");
				}
			}
		}
		else
		{
			System.out.println("Incorrect ATM Number or pin");
			System.exit(status);
		}
		
		scan.close();
		
	}

}