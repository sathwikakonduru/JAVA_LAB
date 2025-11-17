import java.util.*;

class MyException extends Exception {}

public class userdefined_exceptionhandling {
    public static void main(String[] args) {

        System.out.println("Enter a number: ");
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();

        try {
            if (n < 0)
                throw new MyException();
            
            System.out.println("You entered: " + n);
        }
        catch (MyException e) {
            System.out.println("Error: Negative number not allowed!");
        }
    }
}
