public class LargestOfThree {
    public static void main(String[] args) {
        int a = 25;
        int b = 45;
        int c = 30;

        if(a > b){
            if(a > c){
                System.out.printf("Largest number: %d",a);
            }
            else{
                System.out.printf("Largest number: %d",c);
            }
        }
        else{
            if(b > c){
                System.out.printf("Largest number: %d",b);
            }
            else{
                System.out.printf("Largest number: %d",c);
            }
        }
    }
}
