package Assessment_01;
import java.util.Scanner;

public class SumOfEvenAndOdd {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter how many integers you want to read : ");

        int n = sc.nextInt();
        int evenSums = 0;
        int oddSums = 0;

        for(int i=1;i<=n;i++){
            System.out.println("Enter Integer "+i+" :");
            int num = sc.nextInt();

            if(num % 2==0 ){
                evenSums = evenSums + num;
            } else {
                oddSums = oddSums + num;
            }
        }

        System.out.println("Sum of even Number: "+evenSums);
        System.out.println("Sum of odd Numbers: "+oddSums);


    }
}