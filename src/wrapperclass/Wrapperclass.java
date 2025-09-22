package wrapperclass;

public class Wrapperclass {
    public static void main(String[] args) {
        int num = 10;

        // Autoboxing: primitive int to Integer object
        Integer obj = num;

        // Unboxing: Integer object to primitive int
        int n = obj;

        // Convert String to int using Integer wrapper
        String str = "25";
        int parsed = Integer.parseInt(str);

        System.out.println("Primitive int: " + num);
        System.out.println("Integer object: " + obj);
        System.out.println("Back to primitive int: " + n);
        System.out.println("Parsed int from String: " + parsed);
    }
}

