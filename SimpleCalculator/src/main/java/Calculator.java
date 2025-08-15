public class Calculator {

    CalculatorService service;
    public  Calculator(CalculatorService service)
    {
        this.service=service;
    }
    // Addition
    public int add(int a, int b) {
        return service.add(a,b);
    }

    // Subtraction
    public int subtract(int a, int b) {
        return a - b;
    }

    // Multiplication
    public int multiply(int a, int b) {
        return a * b;
    }

    // Division
    public double divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return (double) a / b;
    }
}