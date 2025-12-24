class Calculator {

   
    public int add(int a, int b) {
        return a + b;
    }

    
    public int subtract(int a, int b) {
        return a - b;
    }

  
    public int multiply(int a, int b) {
        return a * b;
    }

    public int divide(int a, int b) {
        if (b == 0) {
            System.out.println("Error: Division by zero is not allowed.");
            return 0;
        } else {
            return a / b;
        }
    }
}




public class Calculator1{
    public static void main(String[] args) {

     
        Calculator calc = new Calculator();

        
        int sum = calc.add(10, 5);
        int diff = calc.subtract(10, 5);
        int prod = calc.multiply(10, 5);
        int quo = calc.divide(10, 5);
        int divZeroTest = calc.divide(10, 0);

        System.out.println("Addition: " + sum);
        System.out.println("Subtraction: " + diff);
        System.out.println("Multiplication: " + prod);
        System.out.println("Division: " + quo);
        System.out.println("Division by zero result: " + divZeroTest);
    }
}



