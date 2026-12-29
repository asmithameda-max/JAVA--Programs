import java.util.Scanner;

public class LargestOfThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a, b, c;

        System.out.println("Enter 3 integers:");

        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();

        if (a == b && b == c) {
            System.out.println("All 3 numbers are equal");
            System.out.println("Largest number: " + a);
        }
        else {
            if (a == b || b == c || a == c) {
                System.out.println("Any 2 numbers are equal");
            }

            if (a >= b && a >= c)
                System.out.println("Largest number: " + a);
            else if (b >= a && b >= c)
                System.out.println("Largest number: " + b);
            else
                System.out.println("Largest number: " + c);
        }

        sc.close();
    }
}
