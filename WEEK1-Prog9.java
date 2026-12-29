import java.util.Scanner;

public class ShoppingDiscount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double amount, discountRate;
        double discountAmount, finalAmount;

        System.out.print("Enter purchase amount: Rs ");
        amount = sc.nextDouble();

        if (amount < 0) {
            System.out.println("Invalid");
        }
        else {
            if (amount < 1000)
                discountRate = 0;
            else if (amount < 5000)
                discountRate = 5;
            else if (amount < 10000)
                discountRate = 10;
            else
                discountRate = 15;

            discountAmount = amount * discountRate / 100;
            finalAmount = amount - discountAmount;

            System.out.println("Original Amount = Rs " + amount);
            System.out.println("Discount Percentage = " + discountRate + "%");
            System.out.println("Discount Amount = Rs " + discountAmount);
            System.out.println("Final Payable Amount = Rs " + finalAmount);
        }

        sc.close();
    }
}
