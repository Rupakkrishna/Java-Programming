public class LCM {
    public static void main(String[] args) {
        int a = 12;
        int b = 18;

        int lcm;
        int copy_a = a;
        int copy_b = b;
        int temp = 0;

        while (copy_b != 0) {
            temp = copy_b;
            copy_b = copy_a % copy_b;
            copy_a = temp;
        }

        lcm = Math.abs(a*b) / copy_a;

        System.out.println("First Number: " + a);
        System.out.println("Second Number: " + b);
        System.out.println("LCM: " + lcm);
    }
}
