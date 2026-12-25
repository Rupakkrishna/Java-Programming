public class PalindromeNumber {
    public static void main(String[] args) {
        int num = 11211;
        int copy_num = num; //copy of the input
        int reverse=0;
        int remainder=0;

        while(copy_num!=0)
        {
            remainder = copy_num%10;
            reverse = ( reverse * 10 ) + remainder;
            copy_num/=10;
        }

        System.out.println("Number: " + num);
        System.out.printf("%d is a %s ", num, num==reverse ? "Palindrome" : "not a palindrome");
    }
}
