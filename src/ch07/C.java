package ch07;

public interface C extends A, B{
    default void m() {
       m2();
    }
}
