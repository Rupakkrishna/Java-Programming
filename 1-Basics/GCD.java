public class GCD {
 public static void main(String[] args) {
    
    int a = 36;
    int b = 48;

    int copy_a = a;
    int copy_b = b;
    int temp = 0;

    while(copy_b!=0)
    {
        temp = copy_b;
        copy_b = copy_a % copy_b;
        copy_a = temp;
    }

    System.out.println("First Number: " + a);
    System.out.println("Second Number: " + b);
    System.out.println("GCD: " + copy_a);
    
 }   
}
