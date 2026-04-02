// @author mohamed imran(255)
import java.util.Scanner;

public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.println("Enter the Salary and years of experience: ");
    int salary = input.nextInt();
    int experience = input.nextInt();

    if(experience > 5) {
        double bonus = (salary*0.05);
        System.out.println("bonus = "+bonus);
    }
    else {
    System.out.println("No bonus");
    }
}