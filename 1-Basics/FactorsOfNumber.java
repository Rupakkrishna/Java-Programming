public class FactorsOfNumber {
    public static void main(String[] args) {
        int num = 12;
        
        System.out.print("Factors of " + num + ": ");

        for(int i=1; i <= num; i++)
        {
            System.out.print(num%i == 0 ? i + " " : "");
        }
    }
}
