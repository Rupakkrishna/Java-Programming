public class FibanocciSeries {
    public static void main(String[] args) {
        int n = 10;

        if(n == 1){
            System.out.println("FibanocciSeries:");
            System.out.println("0");
        }
        else if(n == 2){
            System.out.println("FibanocciSeries:");
            System.out.println("0 1");
        }
        else{
            int prev = 0;
            int current = 1;
            int temp=0;

            System.out.print("FibanocciSeries:\n0 1 ");

            for(int i=3; i <= n; i++){
                temp = current;
                current = current + prev;
                prev = temp;
                System.out.print(current + " ");
            }
            
        }
    }
}
