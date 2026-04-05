class Calculator {
    // 1. Do integers 
    int add(int a, int b) {
        return a + b;
    }

    // 2. Teen integers 
    int add(int a, int b, int c) {
        return a + b + c;
    }

    // 3. Do double values 
    double add(double a, double b) {
        return a + b;
    }
}

public class Q9{
    public static void main(String[] args) {
    	System.out.println("ER BY mudit sharma  24EARCS096");
    	Calculator obj = new Calculator();

        System.out.println("Sum of 2 numbers: " + obj.add(10, 20));       // Pehla method call hoga
        System.out.println("Sum of 3 numbers: " + obj.add(10, 20, 30));   // Doosra method call hoga
        System.out.println("Sum of doubles: " + obj.add(10.5, 20.5));     // Teesra method call hoga
    }
}