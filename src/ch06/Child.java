package ch06;

public class Child extends Parent{
    private final int x = 20;

    public void printX () {
        System.out.println(super.x);
    }
    public static void main(String[] args) {
        Child child = new Child();

        System.out.println(child.x);
    }
}
