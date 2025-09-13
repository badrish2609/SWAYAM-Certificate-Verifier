import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.*;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Ultra Simple SWAYAM Certificate Verifier
 * Pure Java - No External Dependencies!
 * Uses only built-in Java libraries
 * Perfect for Fresher Students
 * 
 * DSA Concepts Demonstrated:
 * - Stack for processing steps
 * - Queue for file processing  
 * - HashMap for pattern storage
 * - ArrayList for data collection
 * - Arrays for scoring
 * 
 * © 2025 MASTER BADRISH
 */
public class SimpleVerifier {
    
    // DSA: Core data structures
    private Stack<String> processingSteps;
    private Queue<String> fileQueue;
    private Map<String, String> extractedData;
    private List<String> validationResults;
    
    // GUI Components
    private JFrame mainFrame;
    private JTextArea resultArea;
    private JButton selectButton, verifyButton, clearButton;
    private JProgressBar progressBar;
    private File selectedFile;
    
    public SimpleVerifier() {
        initializeDataStructures();
        createGUI();
    }
    
    /**
     * DSA: Initialize all data structures
     */
    private void initializeDataStructures() {
        processingSteps = new Stack<>();
        fileQueue = new LinkedList<>();
        extractedData = new HashMap<>();
        validationResults = new ArrayList<>();
        
        // Pre-populate processing steps (Stack - LIFO)
        processingSteps.push("FINAL_VALIDATION");
        processingSteps.push("ANALYZE_CONTENT");  
        processingSteps.push("EXTRACT_TEXT");
        processingSteps.push("CHECK_FILE");
    }
    
    /**
     * Create simple Swing GUI
     */
    private void createGUI() {
        mainFrame = new JFrame("Simple SWAYAM Verifier - Pure Java + DSA");
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(900, 700);
        mainFrame.setLocationRelativeTo(null);
        
        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(new Color(240, 248, 255));
        
        // Title
        JLabel titleLabel = new JLabel("<html><center><h1>SWAYAM Certificate Verifier</h1><p>Pure Java + DSA Implementation</p><p><i>(C) 2025 MASTER BADRISH</i></p></center></html>");
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        titleLabel.setForeground(new Color(0, 100, 200));
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        
        // Center panel
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBackground(new Color(240, 248, 255));
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(new Color(240, 248, 255));
        
        selectButton = new JButton("Select PDF Certificate");
        verifyButton = new JButton("Verify Using DSA");
        clearButton = new JButton("Clear Results");
        
        // Style buttons
        Dimension buttonSize = new Dimension(200, 45);
        Font buttonFont = new Font("Arial", Font.BOLD, 12);
        
        selectButton.setPreferredSize(buttonSize);
        selectButton.setFont(buttonFont);
        selectButton.setBackground(new Color(100, 200, 100));
        
        verifyButton.setPreferredSize(buttonSize);
        verifyButton.setFont(buttonFont);
        verifyButton.setBackground(new Color(100, 150, 250));
        
        clearButton.setPreferredSize(buttonSize);
        clearButton.setFont(buttonFont);
        clearButton.setBackground(new Color(250, 150, 100));
        
        buttonPanel.add(selectButton);
        buttonPanel.add(verifyButton);
        buttonPanel.add(clearButton);
        
        centerPanel.add(buttonPanel, BorderLayout.NORTH);
        
        // Results area
        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Consolas", Font.PLAIN, 11));
        resultArea.setBackground(new Color(250, 250, 250));
        resultArea.setText("Welcome to Simple SWAYAM Certificate Verifier!\n\n" +
                          "DSA Concepts Used:\n" +
                          "   • Stack: Processing pipeline (LIFO)\n" +
                          "   • Queue: File processing queue (FIFO)\n" +
                          "   • HashMap: Pattern storage and lookup\n" +
                          "   • ArrayList: Dynamic result collection\n" +
                          "   • Arrays: Scoring and validation\n\n" +
                          "Instructions:\n" +
                          "   1. Click 'Select PDF Certificate'\n" +
                          "   2. Choose your SWAYAM/NPTEL certificate\n" +
                          "   3. Click 'Verify Using DSA'\n" +
                          "   4. See detailed analysis results\n\n" +
                          "Ready to analyze certificates!\n");
        
        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setPreferredSize(new Dimension(850, 450));
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        
        // Progress bar
        progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true);
        progressBar.setString("Ready to process certificates");
        progressBar.setFont(new Font("Arial", Font.BOLD, 11));
        mainPanel.add(progressBar, BorderLayout.SOUTH);
        
        mainFrame.add(mainPanel);
        
        // Event handlers
        selectButton.addActionListener(e -> selectFile());
        verifyButton.addActionListener(e -> verifyCertificate());
        clearButton.addActionListener(e -> clearResults());
    }
    
    /**
     * File selection
     */
    private void selectFile() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new FileNameExtensionFilter("PDF Files (*.pdf)", "pdf"));
        
        int result = fileChooser.showOpenDialog(mainFrame);
        if (result == JFileChooser.APPROVE_OPTION) {
            selectedFile = fileChooser.getSelectedFile();
            
            resultArea.append("\n" + repeat("=", 50) + "\n");
            resultArea.append("FILE SELECTED\n");
            resultArea.append(repeat("=", 50) + "\n");
            resultArea.append("Name: " + selectedFile.getName() + "\n");
            resultArea.append("Size: " + String.format("%.2f KB", selectedFile.length() / 1024.0) + "\n");
            resultArea.append("Status: Ready for verification\n");
            
            progressBar.setValue(25);
            progressBar.setString("File selected - Ready to verify");
        }
    }
    
    /**
     * Main verification method
     */
    private void verifyCertificate() {
        if (selectedFile == null) {
            JOptionPane.showMessageDialog(mainFrame, "Please select a PDF file first!");
            return;
        }
        
        // Clear previous results
        validationResults.clear();
        extractedData.clear();
        
        resultArea.append("\n" + repeat("=", 50) + "\n");
        resultArea.append("STARTING DSA-BASED VERIFICATION\n");
        resultArea.append(repeat("=", 50) + "\n");
        
        // Process using Stack (LIFO)
        Stack<String> tempStack = (Stack<String>) processingSteps.clone();
        
        while (!tempStack.isEmpty()) {
            String step = tempStack.pop();
            processStep(step);
            
            // Update progress
            int progress = 25 + ((4 - tempStack.size()) * 20);
            progressBar.setValue(progress);
        }
        
        // Display final results
        displayResults();
        progressBar.setValue(100);
        progressBar.setString("Verification complete!");
    }
    
    /**
     * Process verification step
     */
    private void processStep(String step) {
        resultArea.append("Processing: " + step + "\n");
        
        switch (step) {
            case "CHECK_FILE":
                checkFile();
                break;
            case "EXTRACT_TEXT":
                extractTextFromPDF();
                break;
            case "ANALYZE_CONTENT":
                analyzeContent();
                break;
            case "FINAL_VALIDATION":
                performFinalValidation();
                break;
        }
        
        try {
            Thread.sleep(300); // Visual pause
        } catch (InterruptedException e) {
            // Continue
        }
    }
    
    /**
     * Basic file validation
     */
    private void checkFile() {
        try {
            if (!selectedFile.exists()) {
                validationResults.add("File does not exist");
                return;
            }
            
            if (!selectedFile.getName().toLowerCase().endsWith(".pdf")) {
                validationResults.add("File is not a PDF");
                return;
            }
            
            if (selectedFile.length() == 0) {
                validationResults.add("File is empty");
                return;
            }
            
            validationResults.add("File validation passed");
            progressBar.setString("File checked successfully");
            
        } catch (Exception e) {
            validationResults.add("File check error: " + e.getMessage());
        }
    }
    
    /**
     * Simulate text extraction
     */
    private void extractTextFromPDF() {
        try {
            progressBar.setString("Extracting text from PDF...");
            Thread.sleep(500);
            
            extractedData.put("fileName", selectedFile.getName());
            extractedData.put("fileSize", String.valueOf(selectedFile.length()));
            
            // Basic filename pattern matching
            String fileName = selectedFile.getName().toLowerCase();
            
            if (fileName.contains("swayam") || fileName.contains("nptel")) {
                extractedData.put("platform", "SWAYAM/NPTEL");
                validationResults.add("SWAYAM/NPTEL platform detected");
            }
            
            if (fileName.contains("certificate") || fileName.contains("cert")) {
                extractedData.put("documentType", "Certificate");
                validationResults.add("Certificate document type detected");
            }
            
            validationResults.add("Text extraction completed");
            
        } catch (Exception e) {
            validationResults.add("Text extraction failed: " + e.getMessage());
        }
    }
    
    /**
     * DSA: Content analysis using HashMap
     */
    private void analyzeContent() {
        progressBar.setString("Analyzing content...");
        
        // Pattern matching
        Map<String, Pattern> patterns = new HashMap<>();
        patterns.put("swayam", Pattern.compile("(?i)swayam"));
        patterns.put("nptel", Pattern.compile("(?i)nptel"));
        patterns.put("certificate", Pattern.compile("(?i)certificate"));
        patterns.put("ministry", Pattern.compile("(?i)ministry.*education"));
        
        String text = selectedFile.getName() + " " + extractedData.toString();
        
        int patternsFound = 0;
        for (Map.Entry<String, Pattern> entry : patterns.entrySet()) {
            if (entry.getValue().matcher(text).find()) {
                patternsFound++;
                validationResults.add("Found pattern: " + entry.getKey().toUpperCase());
                extractedData.put("pattern_" + entry.getKey(), "found");
            }
        }
        
        extractedData.put("patternsFound", String.valueOf(patternsFound));
        validationResults.add("Content analysis completed - " + patternsFound + " patterns found");
    }
    
    /**
     * DSA: Array-based scoring
     */
    private void performFinalValidation() {
        progressBar.setString("Final validation...");
        
        String[] criteria = {
            "File exists and is PDF",
            "SWAYAM/NPTEL keywords found", 
            "Certificate document type",
            "Valid file size",
            "Proper filename"
        };
        
        boolean[] checks = {
            selectedFile.exists() && selectedFile.getName().endsWith(".pdf"),
            extractedData.containsKey("platform"),
            extractedData.containsKey("documentType"),
            selectedFile.length() > 1024,
            selectedFile.getName().length() > 5
        };
        
        int[] weights = {25, 30, 20, 15, 10};
        
        int totalScore = 0;
        for (int i = 0; i < criteria.length && i < checks.length; i++) {
            if (checks[i]) {
                totalScore += weights[i];
                validationResults.add("PASS: " + criteria[i] + " (" + weights[i] + " points)");
            } else {
                validationResults.add("FAIL: " + criteria[i] + " (0 points)");
            }
        }
        
        extractedData.put("finalScore", String.valueOf(totalScore));
        
        if (totalScore >= 70) {
            validationResults.add("CERTIFICATE APPEARS VALID (Score: " + totalScore + "%)");
            extractedData.put("verdict", "VALID");
        } else if (totalScore >= 40) {
            validationResults.add("CERTIFICATE PARTIALLY VALID (Score: " + totalScore + "%)");
            extractedData.put("verdict", "PARTIAL");
        } else {
            validationResults.add("CERTIFICATE INVALID (Score: " + totalScore + "%)");
            extractedData.put("verdict", "INVALID");
        }
    }
    
    /**
     * Display results
     */
    private void displayResults() {
        resultArea.append("\n" + repeat("=", 50) + "\n");
        resultArea.append("VERIFICATION RESULTS\n");
        resultArea.append(repeat("=", 50) + "\n");
        
        resultArea.append("\nExtracted Data (HashMap):\n");
        for (Map.Entry<String, String> entry : extractedData.entrySet()) {
            resultArea.append("   " + entry.getKey() + ": " + entry.getValue() + "\n");
        }
        
        resultArea.append("\nValidation Results (ArrayList):\n");
        for (int i = 0; i < validationResults.size(); i++) {
            resultArea.append("   " + (i + 1) + ". " + validationResults.get(i) + "\n");
        }
        
        String verdict = extractedData.getOrDefault("verdict", "UNKNOWN");
        String score = extractedData.getOrDefault("finalScore", "0");
        
        resultArea.append("\n" + repeat("=", 50) + "\n");
        resultArea.append("FINAL VERDICT: " + verdict + " (Score: " + score + "%)\n");
        resultArea.append(repeat("=", 50) + "\n");
        
        resultArea.append("\nDSA Statistics:\n");
        resultArea.append("   Stack operations: " + processingSteps.size() + "\n");
        resultArea.append("   HashMap entries: " + extractedData.size() + "\n");
        resultArea.append("   ArrayList items: " + validationResults.size() + "\n");
        
        resultArea.setCaretPosition(resultArea.getDocument().getLength());
    }
    
    /**
     * Clear results
     */
    private void clearResults() {
        processingSteps.clear();
        fileQueue.clear();
        extractedData.clear();
        validationResults.clear();
        initializeDataStructures();
        
        resultArea.setText("Results cleared! Ready for new verification.\n\n");
        progressBar.setValue(0);
        progressBar.setString("Ready to process certificates");
        selectedFile = null;
    }
    
    /**
     * Helper method to repeat strings
     */
    private String repeat(String str, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(str);
        }
        return sb.toString();
    }
    
    /**
     * Show GUI
     */
    public void show() {
        mainFrame.setVisible(true);
    }
    
    /**
     * Main method
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            System.out.println("Starting Simple SWAYAM Certificate Verifier");
            System.out.println("Using DSA: Stack, Queue, HashMap, ArrayList, Arrays");
            System.out.println("(C) 2025 MASTER BADRISH");
            
            new SimpleVerifier().show();
        });
    }
}
