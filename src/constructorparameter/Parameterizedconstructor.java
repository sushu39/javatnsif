package constructorparameter;

class Student {
    int rollNo;
    String name;

    Student(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }

    void display() {
        System.out.println("Roll No: " + rollNo + ", Name: " + name);
    }
}
public class Parameterizedconstructor {

	public static void main(String[] args) {
		Student s = new Student(101, "Alice");
        s.display();
    }
}