import java.util.Scanner;

public class ATMWithdrawal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double balance, withdrawal;

        System.out.print("Enter account balance: Rs ");
        balance = sc.nextDouble();

        System.out.print("Enter withdrawal amount: Rs ");
        withdrawal = sc.nextDouble();

        if (balance < 0) {
            System.out.println("Invalid balance");
        }
        else if (withdrawal <= 0) {
            System.out.println("Invalid withdrawal amount");
        }
        else if (withdrawal % 100 != 0) {
            System.out.println("Error: Amount must be a multiple of 100");
        }
        else if (withdrawal > balance) {
            System.out.println("Error: Insufficient balance");
        }
        else {
            balance = balance - withdrawal;

            System.out.println("Withdrawal Successful");
            System.out.println("Remaining Balance: Rs " + balance);
        }

        sc.close();
    }
}
