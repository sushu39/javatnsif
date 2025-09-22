package stringmethods;

public class Stringmethods {
    public static void main(String[] args) {
        String str1 = "Hello";
        String str2 = "World";

        System.out.println("Original String 1: " + str1);
        System.out.println("Original String 2: " + str2);

        System.out.println("Length of str1: " + str1.length());
        System.out.println("Character at index 1 of str1: " + str1.charAt(1));
        System.out.println("Compare str1 to str2: " + str1.compareTo(str2));
        System.out.println("Concatenation: " + str1.concat(" " + str2));
        System.out.println("str1 contains 'll': " + str1.contains("ll"));
        System.out.println("str1 equals str2: " + str1.equals(str2));
        System.out.println("str1 in uppercase: " + str1.toUpperCase());
        System.out.println("str2 in lowercase: " + str2.toLowerCase());
        System.out.println("Replace 'l' with 'p' in str1: " + str1.replace('l', 'p'));

        String[] parts = (str1 + " " + str2).split(" ");
        System.out.println("Split string:");
        for (String part : parts) {
            System.out.println(part);
        }
    }
}
