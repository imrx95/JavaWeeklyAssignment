
import java.util.Scanner;
public class level1C {
    



    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number1: ");
        int num1 = input.nextInt();

        System.out.print("Enter number2: ");
        int num2 = input.nextInt();

        System.out.print("Enter number3: ");
        int num3 = input.nextInt();

        if (num1 >= num2 && num1 >= num3) {
            System.out.println("First number is the largest");
        } else if (num2 >= num1 && num2 >= num3) {
            System.out.println("Second number is the largest");
        } else {
            System.out.println("Third number is the largest");
        }

        input.close();
    }
}