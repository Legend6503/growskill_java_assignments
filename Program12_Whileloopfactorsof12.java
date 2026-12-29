package day1;

public class Program12_Whileloopfactorsof12 {

    public static void main(String[] args) {

        int num = 1;

        while (num <= 12) {

            if (12 % num == 0) {
                System.out.print(num);

                if (num < 12) {
                    System.out.print(", ");
                }
            }

            num++;
        }
    }
}