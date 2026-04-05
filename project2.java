import java.net.InetAddress;

public class project2 {
    public static void main(String[] args) {
        System.out.println("ER by mudit sharma 24EARCS096");
        
        // Tere network ka base (Pehle 3 part)
        String subnet = "192.168.179"; 
        int timeout = 1000; // 1 second timeout for speed

        System.out.println("Scanning network range: " + subnet + ".1 to " + subnet + ".254\n");

        for (int i = 1; i <= 254; i++) {
            String host = subnet + "." + i;
            
            // Multithreading ka simple tarika (Lambda expression)
            new Thread(() -> {
                try {
                    InetAddress address = InetAddress.getByName(host);
                    if (address.isReachable(timeout)) {
                        System.out.println("[+] FOUND LIVE: " + host + " (" + address.getHostName() + ")");
                    }
                } catch (Exception e) {
                    // Ignore errors for speed
                }
            }).start();
        }
    }
}