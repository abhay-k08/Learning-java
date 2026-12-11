class Calculator {

    int a; // Instance variable

    // Addition method
    public int add(int n1, int n2) {
        int r = n1 + n2;
        return r;
    }

    // Multiplication method
    public int multiply(int a, int b) {
        int c = a * b;
        return c;
    }
}

public class object {

    public static void main(String[] args) {

        int num1 = 20;
        int num2 = 6;

        // Creating an object
        // ClassName reference = new ClassName();

        Calculator calc = new Calculator();

        // Calling addition method
        int result = calc.add(num1, num2);
        System.out.println("Addition: " + result);

        // Calling multiplication method
        int result2 = calc.multiply(num1, num2);
        System.out.println("Multiplication: " + result2);
    }
}