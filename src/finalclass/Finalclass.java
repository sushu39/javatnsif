package finalclass;

final class Parent {
    void display() {
        System.out.println("This is a final class");
    }
}

// class Child extends Parent { } // This will cause a compile-time error

public class Finalclass {

    public static void main(String[] args) {
        Parent p = new Parent();
        p.display();
    }
}
