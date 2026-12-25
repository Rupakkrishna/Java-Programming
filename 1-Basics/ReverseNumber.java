public class ReverseNumber {
    public static void main(String[] args) {
        int num = 12345; // input
        int reverse = 0;
        int copy_num = num; // copy of input
        int remainder = 0;

        while( copy_num!=0 )
        {
            remainder = copy_num%10;
            reverse = ( reverse * 10 ) + (remainder);
            copy_num/=10;
        }

        System.out.println("Original Number: " + num);
        System.out.println("Reversed Number: " + reverse);
    }
}
