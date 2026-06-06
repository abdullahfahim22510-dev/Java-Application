import java.util.Scanner;

public class SmartACController {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double totalTemp = 0;
        int ecoHours = 0;
        boolean severeOverheating = false;

        for (int hour = 1; hour <= 8; hour++) {

            System.out.print("Enter temperature for hour " + hour + ": ");
            double temperature = input.nextDouble();

            totalTemp += temperature;

            if (temperature > 26) {
                System.out.println("AC Status: ON");
            }
            else if (temperature >= 20 && temperature <= 26) {
                System.out.println("AC Status: ECO Mode");
                ecoHours++;
            }
            else {
                System.out.println("AC Status: OFF");
            }

            if (temperature >= 30) {
                severeOverheating = true;
            }

            System.out.println();
        }

        double averageTemp = totalTemp / 8;

        System.out.println(" Daily Summary ");
        System.out.println("Average Temperature: " + averageTemp);
        System.out.println("Hours in ECO Mode: " + ecoHours);

        if (severeOverheating) {
            System.out.println("Alert: Severe Overheating!");
        }

    }
}