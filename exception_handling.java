import java.util.Scanner;

public class exception_handling {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number to divide 10 by: ");
        int n = sc.nextInt();

        try {
            int result = 10 / n;   
            System.out.println("Result = " + result);
        }
        catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero!");
        }
    }
}
