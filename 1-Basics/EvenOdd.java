import java.util.Scanner;
public class EvenOdd {
    public static void main(String[] args) {
        Scanner kbrd = new Scanner(System.in);

        int num;

        System.out.println("Enter the number: ");
        num = kbrd.nextInt();
        System.out.println();
        
        if(num%2 == 0){
            System.out.printf("%d is Even",num);
        }
        else{
            System.out.printf("%d is Odd",num);
        }

        kbrd.close();
    }
}
