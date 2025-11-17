import java.util.*;

class Armstrong {
  public static void main(String[] args) {

    Scanner s = new Scanner(System.in);

    System.out.print("Enter a number: ");
    int n = s.nextInt();

    int temp = n, sum = 0;

    while(temp > 0){
      int d = temp % 10;
      sum += d*d*d;
      temp /= 10;
    }

    if(sum == n)
      System.out.println("Armstrong Number");
    else
      System.out.println("Not Armstrong");
  }
}
