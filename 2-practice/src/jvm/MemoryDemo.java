package jvm;

class Box {
    int value;

    Box(int value) {
        this.value = value;
    }
}

public class MemoryDemo {
    public static void main(String[] args) {

        int a = 10;
        int b = a;

        b = 20;

        Box first = new Box(10);
        Box second = first;

        second.value = 20;

        System.out.println(a);
        System.out.println(b);
        System.out.println(first.value);
        System.out.println(second.value);
    }
}