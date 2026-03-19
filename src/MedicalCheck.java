import java.util.Scanner;

public class MedicalCheck {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Do you have a medical cause? (y/n): ");
        char choice = sc.next().charAt(0);

        if (choice == 'y') {
            System.out.println("You are not allowed to sit in the exam.");
        } else if (choice == 'n') {
            System.out.println("You can sit in the exam.");
        } else {
            System.out.println("Invalid input.");
        }

        sc.close();
    }
}