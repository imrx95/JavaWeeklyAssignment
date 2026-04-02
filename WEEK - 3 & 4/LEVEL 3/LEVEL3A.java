// @author mohamed imran(255)
import java.util.Scanner;

class LEVEL3A {
    public static void main(String[] args) { 
        Scanner input = new Scanner(System.in);
        
    System.out.println("Enter year to find its a leap year or not: ");

    int year = input.nextInt();

    if(year % 4 == 0) {
        System.out.println("It's a Leap Year");
        }

        else if(year % 400 ==0) {
            System.out.println("It's a Leap Year");
        }
        else if(year % 100 !=0) {
            System.out.println("It's Not a Leap Year");

        }
        else{
            System.out.println("It's Not a Leap Year");
        }

    
    }
}