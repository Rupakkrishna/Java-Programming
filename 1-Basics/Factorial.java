public class Factorial {
    public static void main(String[] args) {
        int n=5; //input
        int fact=1;
        int copy_n=n;

        while(copy_n!=1)
        {
            fact*=copy_n;
            copy_n-=1;
        }
        System.out.println("Number: " + n);
        System.out.println("Factorial: " + fact);
    }
}
