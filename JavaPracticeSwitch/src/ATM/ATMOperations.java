package ATM;

import java.sql.SQLOutput;
import java.util.Scanner;
public class ATMOperations {
    public static void main(String[] args) {
        int amount = 0;
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("Which operation you want to perform ?\n 1.CheckBalance \n 2.Deposit \n 3.Withdraw \n 4.Exit.. \n");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Available balance " + amount);
                    break;
                case 2:
                    System.out.println("Entered the amount you want to deposit: ");
                    int damount = sc.nextInt();
                    amount = amount + damount;
                    System.out.println("Amount credited"+damount);
                    System.out.println("Available balance "+amount);
                    break;
                case 3:
                    System.out.println("Entered the amount you want to withdraw: ");
                    int wamount = sc.nextInt();
                    amount = amount - wamount;
                    System.out.println("Amount debited "+wamount);
                    System.out.println("Available balance "+amount);
                    break;
                case 4:
                    System.out.println("Exiting..Thank you!");
                    return;
                default:
                    System.out.println("Invalid input entered..");
            }
        }
    }
}
