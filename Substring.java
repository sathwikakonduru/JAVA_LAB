import java.util.*;

class Substring {
  public static void main(String[] args) {
    Scanner s = new Scanner(System.in);

    System.out.print("Enter a word: ");
    String w = s.next();

    System.out.print("Enter start index: ");
    int a = s.nextInt();

    System.out.print("Enter end index: ");
    int b = s.nextInt();

    System.out.println("Substring: " + w.substring(a, b));
  }
}
