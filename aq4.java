public class aq4 {
    public static void main (String[]args){
    System.out.println("ER BY mudit sharma  24EARCS096 ");
        int n = 10; 

   
        for (int i = 1; i <= n; i++) {
            
            int count = 0; 

            
            for (int j = 1; j <= i; j++) {
                if (i % j == 0) {
                    count++;
                }
            }

           
            if (count == 2) {
                System.out.println("The prime number between the gap is " + i);
            }
        }
    }
}