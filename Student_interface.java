import java.util.*;

interface Student {
    void get();
    void show();
}

class Info implements Student {
    String name;

    public void get() {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter name: ");
        name = s.nextLine();
    }

    public void show() {
        System.out.println("Name: " + name);
    }
}


class Student_interface {
    public static void main(String[] args) {
        Info ob = new Info();
        ob.get();
        ob.show();
    }
}
