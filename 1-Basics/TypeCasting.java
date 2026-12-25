public class TypeCasting {
    public static void main(String[] args) {
        int  n = 100;
        double implicit = n;

        double value = 99.99;
        int explicit = (int) value;

        System.out.println("Implicit Type Casting: ");
        System.out.println("Integer value: " + n);
        System.out.println("Double value: " + implicit + "\n");
        
        System.out.println("Explicit Type Casting: ");
        System.out.println("Double value: " + value);
        System.out.println("Integer value: " + explicit);
    }
}
