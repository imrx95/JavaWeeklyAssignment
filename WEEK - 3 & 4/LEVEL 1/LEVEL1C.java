// @author mohamed imran(255)
import java.util.Scanner;

class LEVEL1C {
    public static void main(String [] args){
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter three numbers: ");
        int number1 = input.nextInt();
        int number2 = input.nextInt();
        int number3 = input.nextInt();

        if(number1 > number2 && number1 > number3){
            System.out.println("Is the first number the largest? YES");
        }
        if(number2 > number1 && number2 > number3){
            System.out.println("Is the Second number the largest? YES");
    }
        if(number3 > number1 && number3 > number2){
            System.out.println("Is the Third number the largest? YES");
    }
input.close();
    }

}