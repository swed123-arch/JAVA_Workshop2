import java.util.Scanner;

public class CheckNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num % 2 == 0) {
            System.out.println("Even number");

            if (num % 4 == 0) {
                System.out.println("Divisible by 4");
            } else {
                System.out.println("Not divisible by 4");
            }

        } else {
            System.out.println("Odd number");

            if (num % 7 == 0) {
                System.out.println("Divisible by 7");
            } else {
                System.out.println("Not divisible by 7");
            }
        }

        sc.close();
    }
}