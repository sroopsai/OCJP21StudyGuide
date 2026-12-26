package ch05.pond.duck;
 class MotherDuck {
    String noise = "quack";
    void quack() {
        System.out.print(noise);            // package access is ok
    }
}