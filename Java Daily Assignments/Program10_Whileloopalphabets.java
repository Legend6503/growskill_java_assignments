package day1;

public class Program10_Whileloopalphabets {

    public static void main(String[] args) {

        char upper = 'A';
        char lower = 'a';

        while (upper <= 'Z') {

            System.out.println(upper + "" + lower);

            upper++;
            lower++;
        }
    }
}