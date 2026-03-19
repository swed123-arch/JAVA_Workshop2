import java.util.Scanner;
public class OldestAndYoungest {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Enter age: ");
int age1 = sc.nextInt();
System.out.println("Enter age: ");
int age2 = sc.nextInt();
if (age1>age2) {
	System.out.println(age1 + " older " + age2 + " youngest");
}
else {
	System.out.println(age2 + " older"  + age1 + " youngest");
}
sc.close();
}
}
