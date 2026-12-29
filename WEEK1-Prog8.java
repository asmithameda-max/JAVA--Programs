import java.util.Scanner;

public class ConsumptionAnalysis {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double electricity, water;

        System.out.print("Enter monthly electricity consumption (units): ");
        electricity = sc.nextDouble();

        System.out.print("Enter monthly water consumption (litres): ");
        water = sc.nextDouble();

        if (electricity < 0 || water < 0) {
            System.out.println("Invalid");
        }
        else if (electricity < 100 && water < 5000) {
            System.out.println("Low Consumption");
        }
        else if ((electricity >= 100 && electricity <= 300)
                || (water >= 5000 && water <= 10000)) {
            System.out.println("Moderate Consumption");
        }
        else {
            System.out.println("High Consumption");
        }

        sc.close();
    }
}
