public class labnewg{
    public static void main(String[] args) {
        System.out.println("Er by yashvardhan singhal (24EARCS188) ");
        int n = 10; // Kahan tak check karna hai

        // 1 se lekar n tak har number (i) ko check karenge
        for (int i = 1; i <= n; i++) {
            
            int count = 0; // Har naye number ke liye count 0 se shuru hoga

            // Check karenge ki 'i' kitne numberon se divide hota hai
            for (int j = 1; j <= i; j++) {
                if (i % j == 0) {
                    count++; // Agar divide hua, toh count badhao
                }
            }

            // Prime number ke sirf 2 factors hote hain (1 aur wo khud)
            if (count == 2) {
                System.out.println("The prime number between the gap is " + i);
            }
        }
    }
}