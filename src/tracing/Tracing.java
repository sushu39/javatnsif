package tracing;

public class Tracing {

    public static void main(String[] args) {
        int a = 10;
        int b = 5;

        System.out.println("Start of program");

        int sum = add(a, b);
        System.out.println("Sum: " + sum);

        int diff = subtract(a, b);
        System.out.println("Difference: " + diff);

        System.out.println("End of program");
    }

    static int add(int x, int y) {
        System.out.println("Inside add method: x=" + x + ", y=" + y);
        return x + y;
    }

    static int subtract(int x, int y) {
        System.out.println("Inside subtract method: x=" + x + ", y=" + y);
        return x - y;
    }
}
