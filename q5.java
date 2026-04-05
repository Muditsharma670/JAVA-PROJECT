import java.util.Scanner;

public class q5 {
    public static void main(String[] args) {
        
        System.out.println("ER BY mudit sharma  24EARCS096");
        
        Scanner scan = new Scanner(System.in);

        System.out.println("Check String Palindrome or not");
        System.out.print("Enter a String: ");
        String str = scan.nextLine();

        boolean isPalindrome = true;
        int len = str.length();

        
        for (int i = 0; i < len / 2; i++) {
        
            if (str.charAt(i) != str.charAt(len - 1 - i)) {
                isPalindrome = false;
                break;
            }
        }

        
        if (isPalindrome) {
            System.out.println(str + " is a Palindrome");
        } else {
            System.out.println(str + " is not a Palindrome");
        }

        scan.close();
    }
}