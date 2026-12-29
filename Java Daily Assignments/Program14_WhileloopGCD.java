package day1;

import java.util.Scanner;

public class Program14_WhileloopGCD {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number:");
        int num1 = sc.nextInt();

        System.out.println("Enter second number:");
        int num2 = sc.nextInt();

        int gcd = 1;
        int num = 1;

        while (num <= num1 && num <= num2) {

            if (num1 % num == 0 && num2 % num == 0) {
                gcd = num;
            }

            num++;
        }

        System.out.println("GCD = " + gcd);

        sc.close();
    }
}