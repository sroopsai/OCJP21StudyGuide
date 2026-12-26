package ch04;

public class StringInterning {
    public static void main(String[] args) {
        String s = "Hello World";
        String s2 = " Hello, World".trim().intern();
        System.out.println(s.equals(s2));
    }
}
