import java.util.Scanner;

public class EligibilityCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int age;

        System.out.print("Enter age: ");
        age = sc.nextInt();

        if (age < 0) {
            System.out.println("Invalid");
        }
        else {
            if (age >= 18) {
                System.out.println("Eligible to vote");
                System.out.println("Eligible to apply driving license");
            }
            else {
                System.out.println("Not eligible to vote");
                System.out.println("Not eligible to apply driving license");
            }

            if (age >= 60) {
                System.out.println("Qualifies as a senior citizen");
            }
            else {
                System.out.println("Does not qualify as a senior citizen");
            }
        }

        sc.close();
    }
}
