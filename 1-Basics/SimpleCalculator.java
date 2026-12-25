import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {

        int choice;
        int a;
        int b;
        Scanner kbrd = new Scanner(System.in);

        do {
            System.out.println("\nMenu:\n1) Addition\n2) Subtraction\n3) Multiplication\n4) Division\n5)Exit\n");
            System.out.print("Enter your choice: ");
            choice = kbrd.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter the First Number: ");
                    a = kbrd.nextInt();
                    System.out.print("Enter the Second Number: ");
                    b = kbrd.nextInt();
                    System.out.println("\nResult: " + (a + b));
                    break;
                case 2:
                    System.out.print("Enter the First Number: ");
                    a = kbrd.nextInt();
                    System.out.print("Enter the Second Number: ");
                    b = kbrd.nextInt();
                    System.out.println("\nResult: " + (a - b));
                    break;
                case 3:
                    System.out.print("Enter the First Number: ");
                    a = kbrd.nextInt();
                    System.out.print("Enter the Second Number: ");
                    b = kbrd.nextInt();
                    System.out.println("\nResult: " + (a * b));
                    break;
                case 4:
                    System.out.print("Enter the First Number: ");
                    a = kbrd.nextInt();
                    System.out.print("Enter the Second Number: ");
                    b = kbrd.nextInt();
                    System.out.println("\nResult: " + ( b!=0 ? ((double)a / b) : "ArithmeticException Division By Zero"));
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("\nInvalid choice!");
                    break;
            }

        } while (choice != 5);

        kbrd.close();
    }
}
