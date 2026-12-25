public class PrimeNumber {
    public static void main(String[] args) {
        int num = 17;

        if (num < 2) {
            System.out.println("Number: " + num);
            System.out.printf("%d is not a prime Number", num);
        }
        else if(num == 2) {
                System.out.println("Number: " + num);
                System.out.printf("%d is a prime Number", num);
        }
        else {

            for (int i = 2; i < num; i++) {
                if (num % i == 0) {
                    System.out.println("Number: " + num);
                    System.out.printf("%d is not a prime Number", num);
                }
            }
            System.out.println("Number: " + num);
            System.out.printf("%d is a prime Number", num);
        
        }
    }
}
