package Day3;

public class Program_Forlooppattern {

    public static void main(String[] args) {

        for (int i = 1; i <= 15; i++) {

            System.out.print("*");

            if (i % 5 == 0) {
                System.out.println();
            }
        }
    }
}