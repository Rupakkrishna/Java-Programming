public class ArmStrongNumber {
    public static void main(String[] args) {
        
        int n = 9474;
        int copy_n = n;
        int nod = 0;        // number of digits in n

        while(copy_n!=0)
        {
            nod++;
            copy_n/=10;
        }

        copy_n = n;
        int sum = 0;
        int remainder = 0;
        int power = 1;

        while(copy_n!=0)
        {
            remainder = copy_n%10;
            power = 1;
            for(int i=1; i <= nod; i++)
            {
                power *= remainder;
            }
            sum += power;
            copy_n /= 10;
        }

        System.out.printf("%d is %s", n, n == sum ? "an Armstrong number" : "not an Armstrong number");
    }
}
