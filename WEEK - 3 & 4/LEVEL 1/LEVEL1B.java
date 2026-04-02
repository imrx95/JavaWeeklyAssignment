// @author mohamed imran(255)
import java.util.Scanner;

public class LEVEL1B {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter three numbers: ");
        int number1 = input.nextInt();
        int number2 = input.nextInt();
        int number3 = input.nextInt();

        if (number1 < number2 && number1 < number3) {
            System.out.println("Is the first number the smallest? YES");
        } else {
            System.out.println("Is the first number the smallest? NO");
        }

        input.close();
    }
}