package Assessment_01;
import java.util.Scanner;

public class Factorial {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number you want to find Factorial for: ");
        int num = sc.nextInt();

        if(num < 0){
            System.out.println("Factorial is not defined for negative Numbers.");
            return;
        }

        long fact = 1;

        for(int i = 1;i <= num; i++){
            fact = fact * i;
            System.out.println("Step " + i + ": " + fact);
        }

        System.out.println("The factorial of "+num+" is "+fact+".");

        sc.close();

    }
}