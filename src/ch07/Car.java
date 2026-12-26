package ch07;

public final class Car extends Vehicle {

    public static void main(String[] args) {
        var a = new A() {
            @Override
            public void m1() {
                System.out.println("Hello World");
            }

            @Override
            public void m2() {
                A.super.m2();
            }

            @Override
            public void m3() {
                System.out.println("M3");
            }
        };
        a.m1();
    }
}
