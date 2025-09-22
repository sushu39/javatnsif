package finalmethod;

class Parent {
    final void display() {
        System.out.println("This is a final method");
    }
}

class Child extends Parent {
    // Trying to override display() here will cause a compile-time error
}

public class Finalmethod {

    public static void main(String[] args) {
        Child c = new Child();
        c.display();
    }
}
