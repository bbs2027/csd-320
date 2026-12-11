
/*
 * Name: Brandon Sanchez
 * Date: December 11, 2026
 * Assignment: CSD 320 - Module 2
 *
 * Purpose: Calculate the energy required to heat water
 * using the water mass in kilograms, initial and final
 * temperatures in Celsius, and the specific heat
 * capacity of water. Display the result in joules.
 *
 * Coding assistance: OpenAI ChatGPT.
 */

import java.util.Scanner;

public class WaterHeating {
    public static void main(String[] args) {

        // Create a Scanner to receive user input.
        Scanner input = new Scanner(System.in);

        // Allow users to enter their own values so the
        // program is flexible and reusable.

        System.out.print("Enter the amount of water in kilograms: ");
        double waterMass = input.nextDouble();

        System.out.print("Enter the initial temperature in Celsius: ");
        double initialTemperature = input.nextDouble();

        System.out.print("Enter the final temperature in Celsius: ");
        double finalTemperature = input.nextDouble();

        // Determine how many degrees the water temperature changed.
        double temperatureChange = finalTemperature - initialTemperature;

        // Calculate the energy required to heat the water.
        double energy = waterMass * temperatureChange * 4184;

        // Display a descriptive message with the correct unit
        // of measurement so the user understands the result.
        System.out.printf("The energy required is %.2f joules.%n", energy);

        // Close the Scanner.
        input.close();
    }
}
