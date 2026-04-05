import java.net.InetAddress;
import java.util.Scanner;

public class project {
    public static void main(String[] args) {
        // Tera Identifier (Viva/Lab ke liye zaruri)
        System.out.println("ER by mudit sharma 24EARCS096");
        System.out.println("--- Network Vulnerability Scanner: Phase 1 ---");
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter IP Address to scan (e.g., 192.168.1.1): ");
        String ipAddress = sc.next();
        
        int timeout = 3000; // 3 seconds wait time

        try {
            System.out.println("Scanning " + ipAddress + "...");
            InetAddress address = InetAddress.getByName(ipAddress);
            
            // Ye main logic hai jo "Ping" bhejta hai
            if (address.isReachable(timeout)) {
                System.out.println("\n[+] SUCCESS: Host is LIVE!");
                System.out.println("Host Name: " + address.getHostName());
                System.out.println("Canonical Name: " + address.getCanonicalHostName());
            } else {
                System.out.println("\n[-] FAILED: Host is DOWN or blocking ICMP requests.");
            }
        } catch (Exception e) {
            System.out.println("\n[!] ERROR: Could not connect. Check your internet or IP format.");
            e.printStackTrace();
        } finally {
            sc.close();
        }
    }
}