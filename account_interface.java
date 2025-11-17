import java.util.*;

interface Acc {
    void details();
}

class Bank implements Acc {
    public void details() {
        Scanner s = new Scanner(System.in);
        System.out.print("Name: ");
        String n = s.nextLine();
        System.out.print("Acc No: ");
        int a = s.nextInt();
        System.out.println(n + " - " + a);
    }
}

class account_interface {
    public static void main(String[] args) {
        new Bank().details();
    }
}
