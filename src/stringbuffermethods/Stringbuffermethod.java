package stringbuffermethods;

public class Stringbuffermethod {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Hello");

        System.out.println("Original StringBuffer: " + sb);

        // append
        sb.append(" World");
        System.out.println("After append: " + sb);

        // insert
        sb.insert(6, "Java ");
        System.out.println("After insert: " + sb);

        // replace
        sb.replace(6, 10, "C++");
        System.out.println("After replace: " + sb);

        // delete
        sb.delete(6, 9);
        System.out.println("After delete: " + sb);

        // reverse
        sb.reverse();
        System.out.println("After reverse: " + sb);

        // length
        System.out.println("Length of StringBuffer: " + sb.length());
    }
}
