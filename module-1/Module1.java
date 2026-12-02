
/*
 * Name: Brandon B. Sanchez
 * Date: December 1, 2026
 * Course: CSD 320 - Programming with Java
 * Assignment: Module 1 Programming Assignment
 * Purpose: Demonstrate the difference between integer
 * and floating-point arithmetic in Java.
 */

public class Module1 {

    public static void main(String[] args) {

        // Calculate the equation using floating-point numbers.
        double floatingPointResult = 4 * (1.0 - 1.0 / 3.0
                + 1.0 / 5.0 - 1.0 / 7.0 + 1.0 / 9.0
                - 1.0 / 11.0 + 1.0 / 13.0);

        // Calculate the equation using integer numbers.
        int integerResult = 4 * (1 - 1 / 3
                + 1 / 5 - 1 / 7 + 1 / 9
                - 1 / 11 + 1 / 13);

        // Display the floating-point equation and result.
        System.out.println("Floating-Point Equation:");
        System.out.println("4 x (1.0 - 1.0 / 3.0 + 1.0 / 5.0"
                + " - 1.0 / 7.0 + 1.0 / 9.0"
                + " - 1.0 / 11.0 + 1.0 / 13.0)");
        System.out.println("Result: " + floatingPointResult);

        System.out.println();

        // Display the integer equation and result.
        System.out.println("Integer Equation:");
        System.out.println("4 x (1 - 1 / 3 + 1 / 5"
                + " - 1 / 7 + 1 / 9"
                + " - 1 / 11 + 1 / 13)");
        System.out.println("Result: " + integerResult);

        /*
         * Discussion:
         *
         * The floating-point equation produces a decimal
         * result because Java preserves fractional values
         * during floating-point division.
         *
         * The integer equation produces a result of 4
         * because integer division discards the fractional
         * portion of each division operation. For example,
         * 1 / 3 evaluates to 0 instead of approximately 0.333.
         *
         * Floating-point arithmetic is the better choice
         * for this equation because it preserves fractional
         * values and provides a closer approximation of pi.
         * Integer arithmetic is useful when only whole
         * numbers are required, but it is not appropriate
         * for this particular calculation.
         */
    }
}
