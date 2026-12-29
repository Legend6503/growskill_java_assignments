package day1;

import java.util.Scanner;

public class Program13_CalculatorUsingSwitch {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number:");
        int num1 = sc.nextInt();

        System.out.println("Enter second number:");
        int num2 = sc.nextInt();

        System.out.println("Enter operator:");
        char operator = sc.next().charAt(0);

        switch (operator) {

        case '+':
            System.out.println("Result: " + (num1 + num2));
            break;

        case '-':
            System.out.println("Result: " + (num1 - num2));
            break;

        case '*':
            System.out.println("Result: " + (num1 * num2));
            break;

        case '/':
            if (num2 != 0) {
                System.out.println("Result: " + (num1 / num2));
            } else {
                System.out.println("Cannot divide by zero");
            }
            break;

        case '%':
            System.out.println("Result: " + (num1 % num2));
            break;

        default:
            System.out.println("Invalid operator");
        }

        sc.close();
    }
}