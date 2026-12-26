package ch07;

public interface B extends A {
    default void m1() {
        System.out.println("Default Method");
    }

    default void m2() {
        System.out.println("Default Method");
    }
}
