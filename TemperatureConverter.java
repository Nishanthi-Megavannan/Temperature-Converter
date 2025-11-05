import java.util.Scanner;

public class TemperatureConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter temperature value: ");
        double temp = sc.nextDouble();

        System.out.println("Enter current scale (C/F/K): ");
        char from = sc.next().toUpperCase().charAt(0);

        System.out.println("Enter scale to convert to (C/F/K): ");
        char to = sc.next().toUpperCase().charAt(0);

        double result = 0;

        // Convert to Celsius first
        double celsius = 0;
        if (from == 'C') {
            celsius = temp;
        } else if (from == 'F') {
            celsius = (temp - 32) * 5 / 9;
        } else if (from == 'K') {
            celsius = temp - 273.15;
        } else {
            System.out.println("Invalid input scale!");
            return;
        }

        // Convert from Celsius to target
        if (to == 'C') {
            result = celsius;
        } else if (to == 'F') {
            result = (celsius * 9 / 5) + 32;
        } else if (to == 'K') {
            result = celsius + 273.15;
        } else {
            System.out.println("Invalid output scale!");
            return;
        }

        System.out.printf("Converted Temperature: %.2f %c\n", result, to);
    }
}
