package ch07;

public interface A {
    void m1();

    default void m2() {
        System.out.println("Default Method M2");
    }

    void m3();
}
