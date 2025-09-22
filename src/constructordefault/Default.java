package constructordefault;

class Student {
    int rollNo;
    String name;

    Student() {
        rollNo = 0;
        name = "Unknown";
    }

    void display() {
        System.out.println("Roll No: " + rollNo + ", Name: " + name);
    }
}

public class Default{
    public static void main(String[] args) {
        Student s = new Student();
        s.display();
    }
}
