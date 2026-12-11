package gr.aueb.cf.ch1;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello Coding Factory!");

        // JavaScript 
        System.out.println("Welcome to JavaScript programming.");
        System.out.println("Join us and learn Java programming.");
        System.out.println("I am the best programmer.");
    }

    public static void sayHello(String message) {
        System.out.println(message);
    }

    public static int sub(int a, int b) {
        return a - b;
    }

    public static int add(int a, int b) {
        return a + b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static int mod(int a, int b) {
        if (b == 0) return 0;
        return a % b;
    }
}
