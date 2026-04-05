import java.util.Scanner;

public class aq5
{
    public static void main(String[] args) {
        System.out.println("ER BY mudit sharma  24EARCS096");
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();
        
        double sum = 0;
        long fact = 1;
        
        for (int i = 1; i <= n; i++) {
            fact = fact * i; 
            sum = sum + (1.0 / fact); 
        }
        
        System.out.println("Sum of the series is: " + sum);
        sc.close();
    }
}