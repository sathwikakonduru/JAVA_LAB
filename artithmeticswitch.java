import java.util.*;

class artithmeticswitch {
  public static void main(String[] args){
    Scanner s = new Scanner(System.in);

    System.out.print("Enter first number: ");
    int a = s.nextInt();

    System.out.print("Enter second number: ");
    int b = s.nextInt();

    System.out.print("Enter operator (+ - * /): ");
    char op = s.next().charAt(0);

    switch(op){
      case '+': System.out.println("Result: " + (a + b)); break;
      case '-': System.out.println("Result: " + (a - b)); break;
      case '*': System.out.println("Result: " + (a * b)); break;
      case '/': System.out.println("Result: " + (a / b)); break;
      default:  System.out.println("Invalid operator");
    }
  }
}
