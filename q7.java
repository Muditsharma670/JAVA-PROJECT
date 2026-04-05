import java.util.Scanner;

public class q7 {
    public static void main(String[] args) {
        
        System.out.println("ER BY mudit sharma  24EARCS096");
        
        Scanner scan = new Scanner(System.in);

        System.out.println("Quadratic Roots ");
        System.out.print("Enter the coefficients (a, b, c): ");
        double a = scan.nextDouble();
        double b = scan.nextDouble();
        double c = scan.nextDouble();

        
        double d = (b * b) - (4 * a * c);

        if (d == 0) {
        
            double r1 = -b / (2 * a);
            System.out.println("The roots are real & equal");
            System.out.println("r1 = r2 = " + r1);
        } 
        else if (d > 0) {
           
            double t = Math.sqrt(d);
            double r1 = (-b + t) / (2 * a);
            double r2 = (-b - t) / (2 * a);
            System.out.println("The root real & distinct:");
            System.out.println("r1 = " + r1);
            System.out.println("r2 = " + r2);
        } 
        else {
         
            double realpart = -b / (2 * a);
            double imaginaryPart = Math.sqrt(-d) / (2 * a);
            
            System.out.println("The roots are imaginary:");
        
            System.out.printf("r1 = %.2f + %.2fi\n", realpart, imaginaryPart);
            System.out.printf("r2 = %.2f - %.2fi\n", realpart, imaginaryPart);
        }

        scan.close();
    }
}