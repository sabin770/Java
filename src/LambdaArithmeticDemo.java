interface Arithmetic {
    int operate(int a, int b);
}

public class LambdaArithmeticDemo {
    public static void main(String[] args) {
        Arithmetic add = (a, b) -> a + b;
        Arithmetic sub = (a, b) -> a - b;
        Arithmetic mul = (a, b) -> a * b;
        Arithmetic div = (a, b) -> a / b;

        System.out.println("Addition: " + add.operate(10, 5));
        System.out.println("Subtraction: " + sub.operate(10, 5));
        System.out.println("Multiplication: " + mul.operate(10, 5));
        System.out.println("Division: " + div.operate(10, 5));
    }
}