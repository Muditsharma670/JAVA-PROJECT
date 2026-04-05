import java.util.Scanner;
import java.util.Arrays;

public class aq6{ 
    public static void main(String[] args) {
        System.out.println("ER BY mudit sharma  24EARCS096");
        Scanner sc = new Scanner(System.in);

        System.out.print("How many names do you want to sort? ");
        int n = sc.nextInt();
        sc.nextLine(); // Buffer clear

        String[] names = new String[n];

        System.out.println("Enter " + n + " names:");
        for (int i = 0; i < n; i++) {
            names[i] = sc.nextLine();
        }

        
        Arrays.sort(names);

        System.out.println("\nSorted Names (A to Z):");
        for (String name : names) {
            System.out.println(name);
        }
        sc.close();
    }
}