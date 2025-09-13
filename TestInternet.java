import java.net.*;
import java.io.*;

/**
 * Quick Internet Connectivity Test
 */
public class TestInternet {
    public static void main(String[] args) {
        System.out.println("🌐 Testing Internet Connectivity...\n");
        
        String[] testUrls = {
            "https://www.google.com",
            "https://swayam.gov.in", 
            "https://www.microsoft.com",
            "https://github.com"
        };
        
        boolean hasInternet = false;
        
        for (String testUrl : testUrls) {
            try {
                System.out.print("Testing " + testUrl + "... ");
                
                URL url = new URL(testUrl);
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("HEAD");
                connection.setConnectTimeout(5000);
                connection.setReadTimeout(5000);
                connection.setRequestProperty("User-Agent", "TestApp/1.0");
                connection.connect();
                
                int responseCode = connection.getResponseCode();
                if (responseCode >= 200 && responseCode < 300) {
                    System.out.println("✅ SUCCESS (Code: " + responseCode + ")");
                    hasInternet = true;
                } else {
                    System.out.println("⚠️ RESPONSE CODE: " + responseCode);
                }
                
            } catch (Exception e) {
                System.out.println("❌ FAILED: " + e.getMessage());
            }
        }
        
        System.out.println("\n" + (hasInternet ? "✅ Internet connection available!" : "❌ No internet connection detected"));
        
        if (!hasInternet) {
            System.out.println("\n💡 SOLUTIONS:");
            System.out.println("   • Check your WiFi/ethernet connection");
            System.out.println("   • Try disabling firewall temporarily");
            System.out.println("   • Check proxy settings");
            System.out.println("   • The app will work in offline mode with pattern matching");
        }
    }
}
