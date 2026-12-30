package Day3;

public class Program_Forloopbreakfactor {

    public static void main(String[] args) {

        for (int i = 6; i <= 36; i++) {

            if (36 % i == 0) {

                System.out.println("First factor greater than 5 is: " + i);

                break;
            }
        }
    }
}