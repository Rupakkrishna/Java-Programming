public class CountDigits {
    public static void main(String[] args) {
        int num = 123456;
        int count=0;
        int copy_num = num; // copy of input

        while(copy_num!=0)
        {
            count++;
            copy_num/=10;
        }

        System.out.println("Number: " + num);
        System.out.println("Number of digits: " + count);
    }
}
