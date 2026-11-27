import java.util.Scanner;

public class TryCatch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Enter 2 numbers -> ");
            double x = sc.nextDouble();
            double y = sc.nextDouble();
            double z = x / y;
            System.out.println(x + " / " + y + " = " + z);
        } catch (ArithmeticException ex) {
            System.out.println("-----Catch Block-----");
            System.out.println(ex.toString());
        } finally {
            String a = "-----Finally Block-----";
            String b = "Application Designed & Created by";
            String c = "@ Codingal";
            System.out.println(a);
            System.out.println(b);
            System.out.println(c);
            sc.close();
        }
        System.out.println("-----Done-----");
    }
}
