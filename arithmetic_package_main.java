import java.util.*;
import mycalc.arithmeticpackage;

class arithmetic_package_main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        arithmeticpackage obj = new arithmeticpackage();

        System.out.println("Addition = " + obj.add(a,b));
        System.out.println("Subtraction = " + obj.sub(a,b));
        System.out.println("Multiplication = " + obj.mul(a,b));
        System.out.println("Division = " + obj.div(a,b));
    }
}
