import java.util.Scanner;

class  level1B{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number1: ");
        int num1 = input.nextInt();

        System.out.print("Enter number2: ");
        int num2 = input.nextInt();

        System.out.print("Enter number3: ");
        int num3 = input.nextInt();

        if (num1 < num2 && num1 < num3) {
            System.out.println("Yes, the first number is the smallest");
        } else {
            System.out.println("No, the first number is NOT the smallest");
        }

        input.close();
    }
}