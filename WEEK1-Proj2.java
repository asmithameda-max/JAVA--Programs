import java.util.Scanner;

public class EvenOddPositiveNegative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int number;

        System.out.print("Enter integer: ");
        number = sc.nextInt();

        if (number % 2 == 0)
            System.out.println("It is Even");
        else
            System.out.println("It is Odd");

        if (number > 0)
            System.out.println("It is Positive");
        else if (number < 0)
            System.out.println("It is Negative");
        else
            System.out.println("It is Zero");

        sc.close();
    }
}
