import java.io.*;
import java.util.*;

/**
 * Test Certificate Creator for QR Verification Testing
 * Creates sample SWAYAM certificate files for testing the enhanced QR detection
 */
public class CreateTestCertificates {
    
    public static void main(String[] args) {
        System.out.println("🎓 Creating Test SWAYAM Certificates for QR Verification...\n");
        
        // Sample student names
        String[] studentNames = {
            "Rajesh_Kumar",
            "Priya_Sharma", 
            "Arjun_Singh",
            "Sneha_Patel",
            "Rahul_Gupta",
            "Kavya_Reddy",
            "Amit_Verma",
            "Pooja_Jain",
            "Vikash_Yadav",
            "Anita_Mishra"
        };
        
        // Course types for variety
        String[] courseTypes = {
            "Data_Structures_Algorithms",
            "Programming_Python",
            "Machine_Learning",
            "Database_Systems", 
            "Computer_Networks",
            "Software_Engineering",
            "Artificial_Intelligence",
            "Web_Development"
        };
        
        // Create test certificate folder
        File testFolder = new File("test-certificates");
        if (!testFolder.exists()) {
            testFolder.mkdirs();
            System.out.println("📁 Created test-certificates folder");
        }
        
        try {
            // Create genuine certificates (with SWAYAM patterns)
            System.out.println("\n✅ Creating GENUINE test certificates (with SWAYAM patterns):");
            for (int i = 0; i < 5; i++) {
                String studentName = studentNames[i];
                String course = courseTypes[i % courseTypes.length];
                String fileName = String.format("SWAYAM_%s_%s_2024_Certificate.pdf", 
                                               studentName, course);
                
                createTestCertificateFile(testFolder, fileName, studentName, course, true);
                System.out.println("   " + (i+1) + ". " + fileName);
            }
            
            // Create fake certificates (without SWAYAM patterns)
            System.out.println("\n❌ Creating FAKE test certificates (without SWAYAM patterns):");
            for (int i = 5; i < 10; i++) {
                String studentName = studentNames[i];
                String course = courseTypes[i % courseTypes.length];
                String fileName = String.format("Fake_%s_%s_Certificate.pdf", 
                                               studentName, course);
                
                createTestCertificateFile(testFolder, fileName, studentName, course, false);
                System.out.println("   " + (i-4) + ". " + fileName);
            }
            
            System.out.println("\n🎉 Test certificates created successfully!");
            System.out.println("📍 Location: " + testFolder.getAbsolutePath());
            System.out.println("\n🔍 Now you can test the QR verification with these files:");
            System.out.println("   • Genuine certificates should be detected with QR codes");
            System.out.println("   • Fake certificates should be flagged as suspicious");
            System.out.println("   • Enhanced QR detection will focus on bottom-center area");
            
        } catch (Exception e) {
            System.err.println("❌ Error creating test certificates: " + e.getMessage());
        }
    }
    
    /**
     * Create a test certificate file with simulated content
     */
    private static void createTestCertificateFile(File folder, String fileName, 
                                                 String studentName, String course, 
                                                 boolean isGenuine) throws IOException {
        
        File certFile = new File(folder, fileName);
        
        try (PrintWriter writer = new PrintWriter(new FileWriter(certFile))) {
            // Simulate PDF content with certificate text
            writer.println("%PDF-1.4");
            writer.println("% Simulated SWAYAM Certificate Content");
            writer.println();
            writer.println("Certificate of Completion");
            writer.println("========================");
            writer.println();
            writer.println("THIS CERTIFICATE IS AWARDED TO");
            writer.println(studentName.replace("_", " "));
            writer.println();
            writer.println("For successfully completing the course:");
            writer.println(course.replace("_", " "));
            writer.println();
            writer.println("Provider: " + (isGenuine ? "NPTEL-SWAYAM" : "Unknown Institute"));
            writer.println("Duration: 12 Weeks");
            writer.println("Year: 2024");
            writer.println();
            
            if (isGenuine) {
                // Add SWAYAM-specific content for genuine certificates
                writer.println("Verification URL: https://swayam.gov.in/certificate/verify");
                writer.println("Certificate ID: NPTEL24CS01S" + Math.abs(fileName.hashCode()));
                writer.println("QR Code: [Bottom-Center Location]");
                writer.println("Portal: https://swayam.gov.in/nd1_noc24_cs01/certificate/");
            } else {
                // Generic content for fake certificates
                writer.println("Institution: Generic Learning Platform");
                writer.println("Certificate ID: GEN" + Math.abs(fileName.hashCode()));
            }
            
            writer.println();
            writer.println("Grade: Elite + Gold");
            writer.println("Score: 85%");
            writer.println();
            writer.println("Date: September 4, 2025");
            writer.println();
            writer.println("© " + (isGenuine ? "SWAYAM Platform" : "Generic Platform"));
            writer.println("%%EOF");
        }
    }
}
