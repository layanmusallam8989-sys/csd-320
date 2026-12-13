
/*
 * Name: Layan Musallam
 * Date: December 13, 2026
 * Assignment: Module 2
 * Course: CSD-320
 * Description: Calculate the energy needed to heat water.
 */

import java.util.Scanner;

public class WaterEnergy {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Display assignment information
        System.out.println("Name: Layan Musallam");
        System.out.println("Date: December 13, 2026");
        System.out.println("Assignment: Module 2");

        // Ask the user to enter the water mass
        System.out.print("Enter the amount of water in kilograms: ");
        double waterMass = input.nextDouble();

        // Ask the user to enter the initial temperature
        System.out.print("Enter the initial temperature: ");
        double initialTemperature = input.nextDouble();

        // Ask the user to enter the final temperature
        System.out.print("Enter the final temperature: ");
        double finalTemperature = input.nextDouble();

        // Calculate the energy needed to heat the water
        double Q = waterMass * (finalTemperature - initialTemperature) * 4184;

        // Display the result in Joules
        System.out.println("The energy needed is " + Q + " Joules.");

        input.close();
    }
}
