import java.util.Scanner;

public class SumEvenNumbers {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int i = 1;
        int sum = 0;

        while (i <= n) {
            sum = sum + (2 * i); // even numbers: 2, 4, 6...
            i++;
        }

        System.out.println("Sum = " + sum);

        sc.close();
    }
}