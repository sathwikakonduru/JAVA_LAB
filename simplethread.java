import java.util.*;

class MyThread extends Thread {
    public void run() {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String n = s.nextLine();
        System.out.println("Hello " + n);
    }
}

class simplethread {
    public static void main(String[] args) {
        new MyThread().start();
    }
}
