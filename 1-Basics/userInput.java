import java.util.Scanner;

public class userInput {
    public static void main(String[] args) {
        Scanner kbrd = new Scanner(System.in);

        String name;
        int age;

        System.out.println("Enter your name: ");
        name = kbrd.nextLine();
        System.out.println("Enter your age: ");
        age = kbrd.nextInt();

        System.out.println("\nName: " + name);
        System.out.println("Age: " + age);

        kbrd.close();
    }
}
