// @author mohamed imran(255)
import java.util.Scanner;

class LEVEL2C {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter n: ");
        int n = input.nextInt();

        for(int i = 1; i<=n; i++) {
            if(i % 3 == 0 && i % 5 == 0)
                System.out.println("FIZZBUZZ");
            else if(i % 3 == 0)
            System.out.println("FIZZ");
            else if(i % 5 == 0)
            System.out.println("buzz");
        else
            System.out.println(i);
        }



    }
}
