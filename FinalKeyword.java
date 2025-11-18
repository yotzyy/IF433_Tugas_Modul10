package week10.adhityo.id.ac.umn;

final class A {
    final double pi = 3.14;
    
    final void method1() {
        System.out.println("This is a final method.");
    }
}

public class FinalKeyword {
    public static void main(String[] args) {
        A obj = new A();
        System.out.println(obj.pi);
        obj.method1();
    }
}