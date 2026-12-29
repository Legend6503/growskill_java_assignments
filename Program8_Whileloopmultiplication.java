package day1;

public class Program8_Whileloopmultiplication {

    public static void main(String[] args) {

        int num = 1;
        int mult = 2;

        while (num <= 10) {

            int result = mult * num;

            System.out.println(mult + " x " + num + " = " + result);

            num++;
        }
    }
}