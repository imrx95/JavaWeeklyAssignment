// @author mohamed imran(255)
import java.util.Scanner;

class LEVEL2A {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter number to print inbetween odd and even numbers: ");
        int number = input.nextInt();
        for(int i = 1; i<=number; i++) {
            if(i %2 == 0)
                System.out.println(i + " EVEN");
            else
                System.out.println(i + " ODD");
        }



    }
}