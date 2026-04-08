package com.plaralsight;

import java.util.Scanner;

public class CalculatorApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number:");
        int number1 = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter number:");
        int number2 = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter (A)dd ,(S)ubtract,(M)ultiply,(D)ivide: ");
        String name = scanner.nextLine();

        if (name.equals("A")) {
            System.out.println(number1 + " + " + number2 + " = " + (number1 + number2));
        }

        else if (name.equals("S")) {
            System.out.println(number1 + " - " + number2 + " = " +(number1 - number2));
        }
        else if (name.equals("M")) {
            System.out.println(number1 + " * " + number2 + " = " + (number1 * number2));
        }
        else if (name.equals("D")) {
            System.out.println(number1 + " / " + number2 + " = " +(number1 / number2));
        }


    }
}
