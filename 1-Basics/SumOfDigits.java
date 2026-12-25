public class SumOfDigits {
    public static void main(String[] args) {
        int  num = 17;
        int copy_num = num;
        int sum = 0;

        while( copy_num != 0 )
        {
            sum+=(copy_num % 10);
            copy_num /= 10;
        }
        System.out.println("Number: " + num);
        System.out.println("Sum of digits: " + sum);
    }
}
