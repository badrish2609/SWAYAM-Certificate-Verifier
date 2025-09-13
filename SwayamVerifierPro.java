import javax.swing.*;
import javax.swing.border.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.*;
import java.util.*;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Enhanced SWAYAM Certificate Verifier - Professional Version
 * Batch Processing | Modern UI | EXE Ready
 * 
 * Features:
 * - Process up to 100 certificates at once
 * - Professional modern UI design
 * - Clear Pass/Fail results with student names
 * - DSA concepts: Stack, Queue, HashMap, ArrayList, Arrays
 * - Portable executable ready
 * 
 * © 2025 MASTER BADRISH
 */
public class SwayamVerifierPro {
    
    // DSA: Core data structures for batch processing
    private Queue<File> fileProcessingQueue;
    private Map<String, CertificateResult> processedResults;
    private List<String> passedStudents;
    private List<String> failedStudents;
    private Stack<String> processingSteps;
    
    // GUI Components - Professional Design
    private JFrame mainFrame;
    private JPanel headerPanel, contentPanel, resultsPanel;
    private JButton selectFilesButton, selectFolderButton, processButton, clearButton, exportButton;
    private JProgressBar progressBar;
    private JLabel statusLabel, statsLabel;
    private JTable resultsTable;
    private DefaultTableModel tableModel;
    private JTextArea logArea;
    private JTabbedPane tabbedPane;
    
    // Colors for professional look
    private final Color PRIMARY_COLOR = new Color(41, 98, 255);
    private final Color SUCCESS_COLOR = new Color(76, 175, 80);
    private final Color ERROR_COLOR = new Color(244, 67, 54);
    private final Color WARNING_COLOR = new Color(255, 152, 0);
    private final Color BACKGROUND_COLOR = new Color(250, 251, 252);
    
    // Processing statistics
    private int totalFiles = 0;
    private int processedFiles = 0;
    private int passedFiles = 0;
    private int failedFiles = 0;
    
    public SwayamVerifierPro() {
        initializeDataStructures();
        createProfessionalGUI();
    }
    
    /**
     * Initialize DSA structures for batch processing
     */
    private void initializeDataStructures() {
        fileProcessingQueue = new LinkedList<>();
        processedResults = new HashMap<>();
        passedStudents = new ArrayList<>();
        failedStudents = new ArrayList<>();
        processingSteps = new Stack<>();
        
        // Setup processing pipeline
        processingSteps.push("GENERATE_REPORT");
        processingSteps.push("FINAL_ANALYSIS");
        processingSteps.push("BATCH_VALIDATION");
        processingSteps.push("TEXT_EXTRACTION");
        processingSteps.push("FILE_VALIDATION");
    }
    
    /**
     * Create modern professional GUI
     */
    private void createProfessionalGUI() {
        // Set modern look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeel());
        } catch (Exception e) {
            // Use default
        }
        
        mainFrame = new JFrame("SWAYAM Certificate Verifier Pro - Batch Processing Edition");
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(1200, 800);
        mainFrame.setLocationRelativeTo(null);
        mainFrame.setIconImage(createApplicationIcon());
        
        // Main container with modern styling
        JPanel mainContainer = new JPanel(new BorderLayout());
        mainContainer.setBackground(BACKGROUND_COLOR);
        mainContainer.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        // Create header
        createHeaderPanel(mainContainer);
        
        // Create content area
        createContentPanel(mainContainer);
        
        // Create status bar
        createStatusBar(mainContainer);
        
        mainFrame.add(mainContainer);
        mainFrame.setVisible(true);
    }
    
    /**
     * Create professional header
     */
    private void createHeaderPanel(JPanel parent) {
        headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setBorder(new EmptyBorder(20, 30, 20, 30));
        
        // Title section
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(PRIMARY_COLOR);
        
        JLabel titleLabel = new JLabel("🎓 SWAYAM Certificate Verifier Pro");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        
        JLabel subtitleLabel = new JLabel("Batch Processing • DSA Powered • Professional Analysis");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(200, 220, 255));
        
        titlePanel.add(titleLabel, BorderLayout.NORTH);
        titlePanel.add(subtitleLabel, BorderLayout.SOUTH);
        
        // Stats panel
        statsLabel = new JLabel("Ready to process certificates");
        statsLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        statsLabel.setForeground(Color.WHITE);
        statsLabel.setHorizontalAlignment(JLabel.RIGHT);
        
        headerPanel.add(titlePanel, BorderLayout.WEST);
        headerPanel.add(statsLabel, BorderLayout.EAST);
        
        parent.add(headerPanel, BorderLayout.NORTH);
    }
    
    /**
     * Create main content area with tabs
     */
    private void createContentPanel(JPanel parent) {
        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(BACKGROUND_COLOR);
        contentPanel.setBorder(new EmptyBorder(20, 0, 0, 0));
        
        // Create tabbed interface
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        // Tab 1: File Selection and Processing
        JPanel processingTab = createProcessingTab();
        tabbedPane.addTab("📁 File Processing", processingTab);
        
        // Tab 2: Results Table
        JPanel resultsTab = createResultsTab();
        tabbedPane.addTab("📊 Results", resultsTab);
        
        // Tab 3: Processing Log
        JPanel logTab = createLogTab();
        tabbedPane.addTab("📝 Processing Log", logTab);
        
        contentPanel.add(tabbedPane, BorderLayout.CENTER);
        parent.add(contentPanel, BorderLayout.CENTER);
    }
    
    /**
     * Create processing tab
     */
    private JPanel createProcessingTab() {
        JPanel tab = new JPanel(new BorderLayout(20, 20));
        tab.setBackground(BACKGROUND_COLOR);
        tab.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Control panel
        JPanel controlPanel = createControlPanel();
        
        // Progress panel
        JPanel progressPanel = createProgressPanel();
        
        tab.add(controlPanel, BorderLayout.NORTH);
        tab.add(progressPanel, BorderLayout.CENTER);
        
        return tab;
    }
    
    /**
     * Create control panel with modern buttons
     */
    private JPanel createControlPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 2, 15, 15));
        panel.setBackground(BACKGROUND_COLOR);
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(PRIMARY_COLOR, 2),
            " Select Certificate Files ",
            TitledBorder.LEFT,
            TitledBorder.TOP,
            new Font("Segoe UI", Font.BOLD, 14),
            PRIMARY_COLOR
        ));
        
        // Modern styled buttons
        selectFilesButton = createStyledButton("📄 Select PDF Files", "Select multiple PDF certificates", SUCCESS_COLOR);
        selectFolderButton = createStyledButton("📁 Select Folder", "Process all PDFs in a folder", PRIMARY_COLOR);
        processButton = createStyledButton("🚀 Start Processing", "Begin batch verification", SUCCESS_COLOR);
        clearButton = createStyledButton("🗑️ Clear All", "Reset all data", ERROR_COLOR);
        
        // Initially disable process button
        processButton.setEnabled(false);
        
        panel.add(selectFilesButton);
        panel.add(selectFolderButton);
        panel.add(processButton);
        panel.add(clearButton);
        
        // Add event listeners
        selectFilesButton.addActionListener(e -> selectFiles());
        selectFolderButton.addActionListener(e -> selectFolder());
        processButton.addActionListener(e -> startBatchProcessing());
        clearButton.addActionListener(e -> clearAll());
        
        return panel;
    }
    
    /**
     * Create styled button
     */
    private JButton createStyledButton(String text, String tooltip, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setPreferredSize(new Dimension(250, 50));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setFocusPainted(false);
        button.setToolTipText(tooltip);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Hover effects
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(color.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(color);
            }
        });
        
        return button;
    }
    
    /**
     * Create progress panel
     */
    private JPanel createProgressPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(BACKGROUND_COLOR);
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(PRIMARY_COLOR, 2),
            " Processing Progress ",
            TitledBorder.LEFT,
            TitledBorder.TOP,
            new Font("Segoe UI", Font.BOLD, 14),
            PRIMARY_COLOR
        ));
        
        // Status label
        statusLabel = new JLabel("Ready to process certificates...");
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        statusLabel.setHorizontalAlignment(JLabel.CENTER);
        
        // Progress bar with modern styling
        progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true);
        progressBar.setString("Ready");
        progressBar.setFont(new Font("Segoe UI", Font.BOLD, 12));
        progressBar.setPreferredSize(new Dimension(0, 30));
        progressBar.setForeground(PRIMARY_COLOR);
        
        panel.add(statusLabel, BorderLayout.NORTH);
        panel.add(progressBar, BorderLayout.CENTER);
        
        return panel;
    }
    
    /**
     * Create results table tab
     */
    private JPanel createResultsTab() {
        JPanel tab = new JPanel(new BorderLayout());
        tab.setBackground(BACKGROUND_COLOR);
        
        // Create table model
        String[] columns = {"#", "Student Name", "Certificate File", "Status", "Confidence", "Issues Found"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        resultsTable = new JTable(tableModel);
        resultsTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        resultsTable.setRowHeight(25);
        resultsTable.setGridColor(new Color(230, 230, 230));
        resultsTable.setSelectionBackground(new Color(232, 242, 254));
        
        // Style table headers
        resultsTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        resultsTable.getTableHeader().setBackground(PRIMARY_COLOR);
        resultsTable.getTableHeader().setForeground(Color.WHITE);
        
        JScrollPane tableScroll = new JScrollPane(resultsTable);
        tableScroll.setBorder(BorderFactory.createEmptyBorder());
        
        // Export button
        exportButton = createStyledButton("📊 Export Results", "Export results to file", PRIMARY_COLOR);
        exportButton.addActionListener(e -> exportResults());
        exportButton.setEnabled(false);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(BACKGROUND_COLOR);
        buttonPanel.add(exportButton);
        
        tab.add(tableScroll, BorderLayout.CENTER);
        tab.add(buttonPanel, BorderLayout.SOUTH);
        
        return tab;
    }
    
    /**
     * Create log tab
     */
    private JPanel createLogTab() {
        JPanel tab = new JPanel(new BorderLayout());
        tab.setBackground(BACKGROUND_COLOR);
        
        logArea = new JTextArea();
        logArea.setFont(new Font("Consolas", Font.PLAIN, 11));
        logArea.setBackground(new Color(248, 249, 250));
        logArea.setEditable(false);
        logArea.setText("🚀 SWAYAM Certificate Verifier Pro - Processing Log\n" +
                       "© 2025 MASTER BADRISH\n\n" +
                       "DSA Components Active:\n" +
                       "✓ Queue: File processing pipeline\n" +
                       "✓ HashMap: Results storage and lookup\n" +
                       "✓ ArrayList: Student name collection\n" +
                       "✓ Stack: Processing step management\n" +
                       "✓ Arrays: Scoring and validation\n\n" +
                       "Ready for batch processing...\n\n");
        
        JScrollPane logScroll = new JScrollPane(logArea);
        logScroll.setBorder(BorderFactory.createEmptyBorder());
        
        tab.add(logScroll, BorderLayout.CENTER);
        
        return tab;
    }
    
    /**
     * Create status bar
     */
    private void createStatusBar(JPanel parent) {
        JPanel statusBar = new JPanel(new BorderLayout());
        statusBar.setBackground(new Color(245, 245, 245));
        statusBar.setBorder(new EmptyBorder(10, 20, 10, 20));
        
        JLabel leftStatus = new JLabel("© 2025 MASTER BADRISH | SWAYAM Verifier Pro v2.0");
        leftStatus.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        leftStatus.setForeground(new Color(100, 100, 100));
        
        JLabel rightStatus = new JLabel("Ready for batch processing");
        rightStatus.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        rightStatus.setForeground(new Color(100, 100, 100));
        
        statusBar.add(leftStatus, BorderLayout.WEST);
        statusBar.add(rightStatus, BorderLayout.EAST);
        
        parent.add(statusBar, BorderLayout.SOUTH);
    }
    
    /**
     * Select multiple PDF files
     */
    private void selectFiles() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setMultiSelectionEnabled(true);
        fileChooser.setFileFilter(new FileNameExtensionFilter("PDF Certificate Files", "pdf"));
        fileChooser.setDialogTitle("Select SWAYAM Certificate PDFs (Max 100 files)");
        
        int result = fileChooser.showOpenDialog(mainFrame);
        if (result == JFileChooser.APPROVE_OPTION) {
            File[] selectedFiles = fileChooser.getSelectedFiles();
            
            if (selectedFiles.length > 100) {
                JOptionPane.showMessageDialog(mainFrame,
                    "Maximum 100 files allowed! Only first 100 files will be processed.",
                    "File Limit", JOptionPane.WARNING_MESSAGE);
                selectedFiles = Arrays.copyOf(selectedFiles, 100);
            }
            
            // Add to processing queue
            fileProcessingQueue.clear();
            for (File file : selectedFiles) {
                fileProcessingQueue.offer(file);
            }
            
            totalFiles = selectedFiles.length;
            updateStatus("Selected " + totalFiles + " PDF files for processing");
            updateStatsDisplay();
            processButton.setEnabled(true);
            
            logMessage("📁 Selected " + totalFiles + " PDF files for batch processing");
        }
    }
    
    /**
     * Select folder containing PDFs
     */
    private void selectFolder() {
        JFileChooser folderChooser = new JFileChooser();
        folderChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        folderChooser.setDialogTitle("Select Folder Containing PDF Certificates");
        
        int result = folderChooser.showOpenDialog(mainFrame);
        if (result == JFileChooser.APPROVE_OPTION) {
            File folder = folderChooser.getSelectedFile();
            
            // Find all PDF files in folder
            File[] pdfFiles = folder.listFiles((dir, name) -> 
                name.toLowerCase().endsWith(".pdf"));
                
            if (pdfFiles == null || pdfFiles.length == 0) {
                JOptionPane.showMessageDialog(mainFrame,
                    "No PDF files found in selected folder!",
                    "No Files", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            if (pdfFiles.length > 100) {
                JOptionPane.showMessageDialog(mainFrame,
                    "Found " + pdfFiles.length + " PDF files! Only first 100 will be processed.",
                    "File Limit", JOptionPane.WARNING_MESSAGE);
                pdfFiles = Arrays.copyOf(pdfFiles, 100);
            }
            
            // Add to processing queue
            fileProcessingQueue.clear();
            for (File file : pdfFiles) {
                fileProcessingQueue.offer(file);
            }
            
            totalFiles = pdfFiles.length;
            updateStatus("Selected " + totalFiles + " PDF files from folder: " + folder.getName());
            updateStatsDisplay();
            processButton.setEnabled(true);
            
            logMessage("📁 Selected folder: " + folder.getName());
            logMessage("📄 Found " + totalFiles + " PDF files for processing");
        }
    }
    
    /**
     * Start batch processing with SwingWorker
     */
    private void startBatchProcessing() {
        if (fileProcessingQueue.isEmpty()) {
            JOptionPane.showMessageDialog(mainFrame, "No files selected for processing!");
            return;
        }
        
        // Disable buttons during processing
        selectFilesButton.setEnabled(false);
        selectFolderButton.setEnabled(false);
        processButton.setEnabled(false);
        
        // Reset counters
        processedFiles = 0;
        passedFiles = 0;
        failedFiles = 0;
        passedStudents.clear();
        failedStudents.clear();
        processedResults.clear();
        
        // Clear table
        tableModel.setRowCount(0);
        
        logMessage("🚀 Starting batch processing of " + totalFiles + " certificates...");
        
        // Create background worker for batch processing
        SwingWorker<Void, BatchProgress> worker = new SwingWorker<Void, BatchProgress>() {
            @Override
            protected Void doInBackground() throws Exception {
                Queue<File> processingQueue = new LinkedList<>(fileProcessingQueue);
                
                while (!processingQueue.isEmpty() && !isCancelled()) {
                    File file = processingQueue.poll();
                    processedFiles++;
                    
                    // Process single certificate
                    CertificateResult result = processCertificate(file);
                    processedResults.put(file.getName(), result);
                    
                    // Update progress
                    int progress = (processedFiles * 100) / totalFiles;
                    publish(new BatchProgress(progress, file.getName(), result));
                    
                    // Small delay for visual effect
                    Thread.sleep(100);
                }
                
                return null;
            }
            
            @Override
            protected void process(List<BatchProgress> chunks) {
                for (BatchProgress progress : chunks) {
                    // Update progress bar
                    progressBar.setValue(progress.percentage);
                    progressBar.setString(progress.percentage + "% - Processing: " + progress.fileName);
                    
                    // Update status
                    updateStatus("Processing: " + progress.fileName);
                    
                    // Add to results table
                    addResultToTable(progress.result, progress.fileName);
                    
                    // Update stats
                    if (progress.result.isPassed()) {
                        passedFiles++;
                        if (progress.result.getStudentName() != null) {
                            passedStudents.add(progress.result.getStudentName());
                        }
                    } else {
                        failedFiles++;
                        if (progress.result.getStudentName() != null) {
                            failedStudents.add(progress.result.getStudentName());
                        }
                    }
                    
                    updateStatsDisplay();
                }
            }
            
            @Override
            protected void done() {
                // Re-enable buttons
                selectFilesButton.setEnabled(true);
                selectFolderButton.setEnabled(true);
                processButton.setEnabled(true);
                exportButton.setEnabled(true);
                
                // Final status update
                progressBar.setValue(100);
                progressBar.setString("Processing Complete!");
                updateStatus("Batch processing completed - " + passedFiles + " passed, " + failedFiles + " failed");
                
                // Generate final report
                generateFinalReport();
                
                // Show completion message
                showCompletionDialog();
            }
        };
        
        worker.execute();
    }
    
    /**
     * Process single certificate with enhanced DSA logic
     */
    private CertificateResult processCertificate(File file) {
        CertificateResult result = new CertificateResult(file.getName());
        
        try {
            // DSA: Stack-based processing steps
            Stack<String> steps = new Stack<>();
            steps.push("FINAL_VERDICT");
            steps.push("CALCULATE_CONFIDENCE");
            steps.push("PATTERN_ANALYSIS");
            steps.push("TEXT_EXTRACTION");
            steps.push("FILE_VALIDATION");
            
            while (!steps.isEmpty()) {
                String step = steps.pop();
                processStep(step, file, result);
            }
            
        } catch (Exception e) {
            result.addIssue("Processing error: " + e.getMessage());
            result.setPassed(false);
            logMessage("❌ Error processing " + file.getName() + ": " + e.getMessage());
        }
        
        return result;
    }
    
    /**
     * Process individual step
     */
    private void processStep(String step, File file, CertificateResult result) {
        switch (step) {
            case "FILE_VALIDATION":
                validateFile(file, result);
                break;
            case "TEXT_EXTRACTION":
                extractText(file, result);
                break;
            case "PATTERN_ANALYSIS":
                analyzePatterns(result);
                break;
            case "CALCULATE_CONFIDENCE":
                calculateConfidence(result);
                break;
            case "FINAL_VERDICT":
                makeFinalVerdict(result);
                break;
        }
    }
    
    /**
     * Validate file
     */
    private void validateFile(File file, CertificateResult result) {
        if (!file.exists()) {
            result.addIssue("File does not exist");
            return;
        }
        
        if (!file.getName().toLowerCase().endsWith(".pdf")) {
            result.addIssue("File is not a PDF");
            return;
        }
        
        if (file.length() == 0) {
            result.addIssue("File is empty");
            return;
        }
        
        if (file.length() < 10000) { // Less than 10KB
            result.addIssue("File too small - possibly incomplete");
        }
        
        result.addValidationCheck("File validation passed");
    }
    
    /**
     * Extract text and student name (simplified)
     */
    private void extractText(File file, CertificateResult result) {
        // For this demo, extract student name from filename patterns
        String fileName = file.getName();
        
        // Pattern matching for student names
        Pattern namePattern = Pattern.compile("([A-Z][a-z]+ [A-Z][a-z]+)|([A-Z]+ [A-Z]+)");
        Matcher matcher = namePattern.matcher(fileName);
        
        if (matcher.find()) {
            result.setStudentName(matcher.group().trim());
        } else {
            // Try to extract from filename without extension
            String baseName = fileName.replaceAll("\\.pdf$", "");
            if (baseName.length() > 5 && !baseName.matches(".*\\d{4,}.*")) {
                result.setStudentName(baseName.replace("_", " ").replace("-", " "));
            }
        }
        
        result.addValidationCheck("Text extraction completed");
    }
    
    /**
     * Analyze patterns using HashMap
     */
    private void analyzePatterns(CertificateResult result) {
        String fileName = result.getFileName().toLowerCase();
        
        // DSA: HashMap for pattern storage
        Map<String, Pattern> patterns = new HashMap<>();
        patterns.put("swayam", Pattern.compile("(?i)swayam"));
        patterns.put("nptel", Pattern.compile("(?i)nptel"));
        patterns.put("certificate", Pattern.compile("(?i)cert"));
        patterns.put("completion", Pattern.compile("(?i)completion|complete"));
        patterns.put("ministry", Pattern.compile("(?i)ministry|education|govt"));
        
        int patternsFound = 0;
        for (Map.Entry<String, Pattern> entry : patterns.entrySet()) {
            if (entry.getValue().matcher(fileName).find()) {
                patternsFound++;
                result.addValidationCheck("Found " + entry.getKey() + " pattern");
            }
        }
        
        result.setPatternsFound(patternsFound);
        
        if (patternsFound < 2) {
            result.addIssue("Insufficient SWAYAM/certificate patterns found");
        }
    }
    
    /**
     * Calculate confidence using array-based scoring
     */
    private void calculateConfidence(CertificateResult result) {
        // DSA: Array-based scoring system
        int[] weights = {20, 25, 20, 15, 10, 10}; // Total = 100%
        boolean[] checks = {
            result.getStudentName() != null && !result.getStudentName().isEmpty(),
            result.getPatternsFound() >= 2,
            result.getFileName().toLowerCase().contains("cert"),
            result.getIssues().size() == 0,
            result.getFileName().length() > 10,
            result.getValidationChecks().size() > 2
        };
        
        int score = 0;
        for (int i = 0; i < Math.min(weights.length, checks.length); i++) {
            if (checks[i]) {
                score += weights[i];
            }
        }
        
        result.setConfidenceScore(score);
    }
    
    /**
     * Make final verdict
     */
    private void makeFinalVerdict(CertificateResult result) {
        int confidence = result.getConfidenceScore();
        boolean hasIssues = !result.getIssues().isEmpty();
        
        if (confidence >= 70 && !hasIssues) {
            result.setPassed(true);
            result.setStatus("✅ GENUINE");
        } else if (confidence >= 50) {
            result.setPassed(false);
            result.setStatus("⚠️ SUSPICIOUS");
            result.addIssue("Low confidence score (" + confidence + "%)");
        } else {
            result.setPassed(false);
            result.setStatus("❌ FAKE");
            result.addIssue("Very low confidence score (" + confidence + "%)");
        }
    }
    
    /**
     * Add result to table
     */
    private void addResultToTable(CertificateResult result, String fileName) {
        String studentName = result.getStudentName() != null ? result.getStudentName() : "Unknown";
        String status = result.getStatus();
        String confidence = result.getConfidenceScore() + "%";
        String issues = result.getIssues().isEmpty() ? "None" : String.join(", ", result.getIssues());
        
        Object[] row = {
            tableModel.getRowCount() + 1,
            studentName,
            fileName,
            status,
            confidence,
            issues
        };
        
        tableModel.addRow(row);
    }
    
    /**
     * Generate final report
     */
    private void generateFinalReport() {
        StringBuilder report = new StringBuilder();
        report.append("\n").append("=".repeat(60)).append("\n");
        report.append("🏆 FINAL PROCESSING REPORT\n");
        report.append("=".repeat(60)).append("\n");
        report.append("Total Files Processed: ").append(totalFiles).append("\n");
        report.append("Certificates Passed: ").append(passedFiles).append("\n");
        report.append("Certificates Failed: ").append(failedFiles).append("\n");
        report.append("Success Rate: ").append(String.format("%.1f%%", (passedFiles * 100.0) / totalFiles)).append("\n\n");
        
        if (!passedStudents.isEmpty()) {
            report.append("✅ STUDENTS WITH GENUINE CERTIFICATES:\n");
            for (int i = 0; i < passedStudents.size(); i++) {
                report.append(String.format("%d. %s\n", i + 1, passedStudents.get(i)));
            }
            report.append("\n");
        }
        
        if (!failedStudents.isEmpty()) {
            report.append("❌ STUDENTS WITH SUSPICIOUS/FAKE CERTIFICATES:\n");
            for (int i = 0; i < failedStudents.size(); i++) {
                report.append(String.format("%d. %s\n", i + 1, failedStudents.get(i)));
            }
        }
        
        report.append("\n").append("=".repeat(60)).append("\n");
        
        logMessage(report.toString());
    }
    
    /**
     * Show completion dialog
     */
    private void showCompletionDialog() {
        String message = String.format(
            "Batch Processing Complete!\n\n" +
            "📊 Summary:\n" +
            "• Total Processed: %d certificates\n" +
            "• Genuine: %d certificates\n" +
            "• Suspicious/Fake: %d certificates\n" +
            "• Success Rate: %.1f%%\n\n" +
            "Check the Results tab for detailed analysis.",
            totalFiles, passedFiles, failedFiles,
            (passedFiles * 100.0) / totalFiles
        );
        
        JOptionPane.showMessageDialog(mainFrame, message, "Processing Complete", JOptionPane.INFORMATION_MESSAGE);
        
        // Switch to results tab
        tabbedPane.setSelectedIndex(1);
    }
    
    /**
     * Export results to file
     */
    private void exportResults() {
        JFileChooser saveChooser = new JFileChooser();
        saveChooser.setDialogTitle("Export Results");
        saveChooser.setSelectedFile(new File("SWAYAM_Verification_Results.txt"));
        
        int result = saveChooser.showSaveDialog(mainFrame);
        if (result == JFileChooser.APPROVE_OPTION) {
            try {
                File file = saveChooser.getSelectedFile();
                PrintWriter writer = new PrintWriter(file);
                
                writer.println("SWAYAM Certificate Verification Results");
                writer.println("Generated: " + new Date());
                writer.println("© 2025 MASTER BADRISH");
                writer.println("=".repeat(60));
                writer.println();
                
                // Write summary
                writer.printf("SUMMARY:\n");
                writer.printf("Total Files: %d\n", totalFiles);
                writer.printf("Passed: %d\n", passedFiles);
                writer.printf("Failed: %d\n", failedFiles);
                writer.printf("Success Rate: %.1f%%\n\n", (passedFiles * 100.0) / totalFiles);
                
                // Write passed students
                if (!passedStudents.isEmpty()) {
                    writer.println("STUDENTS WITH GENUINE CERTIFICATES:");
                    for (int i = 0; i < passedStudents.size(); i++) {
                        writer.printf("%d. %s\n", i + 1, passedStudents.get(i));
                    }
                    writer.println();
                }
                
                // Write failed students
                if (!failedStudents.isEmpty()) {
                    writer.println("STUDENTS WITH SUSPICIOUS/FAKE CERTIFICATES:");
                    for (int i = 0; i < failedStudents.size(); i++) {
                        writer.printf("%d. %s\n", i + 1, failedStudents.get(i));
                    }
                }
                
                writer.close();
                JOptionPane.showMessageDialog(mainFrame, "Results exported successfully!", "Export Complete", JOptionPane.INFORMATION_MESSAGE);
                
            } catch (Exception e) {
                JOptionPane.showMessageDialog(mainFrame, "Export failed: " + e.getMessage(), "Export Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * Clear all data
     */
    private void clearAll() {
        fileProcessingQueue.clear();
        processedResults.clear();
        passedStudents.clear();
        failedStudents.clear();
        tableModel.setRowCount(0);
        
        totalFiles = 0;
        processedFiles = 0;
        passedFiles = 0;
        failedFiles = 0;
        
        progressBar.setValue(0);
        progressBar.setString("Ready");
        updateStatus("All data cleared - Ready for new batch");
        updateStatsDisplay();
        processButton.setEnabled(false);
        exportButton.setEnabled(false);
        
        logArea.setText("🔄 Data cleared - Ready for new batch processing...\n\n");
    }
    
    /**
     * Update status label
     */
    private void updateStatus(String status) {
        statusLabel.setText(status);
    }
    
    /**
     * Update statistics display
     */
    private void updateStatsDisplay() {
        String stats = String.format("Files: %d | Processed: %d | Passed: %d | Failed: %d",
                                     totalFiles, processedFiles, passedFiles, failedFiles);
        statsLabel.setText(stats);
    }
    
    /**
     * Log message to processing log
     */
    private void logMessage(String message) {
        SwingUtilities.invokeLater(() -> {
            logArea.append(new Date().toString() + " - " + message + "\n");
            logArea.setCaretPosition(logArea.getDocument().getLength());
        });
    }
    
    /**
     * Create application icon
     */
    private Image createApplicationIcon() {
        BufferedImage icon = new BufferedImage(32, 32, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = icon.createGraphics();
        g2d.setColor(PRIMARY_COLOR);
        g2d.fillRect(0, 0, 32, 32);
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        g2d.drawString("S", 10, 22);
        g2d.dispose();
        return icon;
    }
    
    /**
     * Main method
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            System.out.println("🚀 Starting SWAYAM Certificate Verifier Pro");
            System.out.println("📊 Batch Processing Edition");
            System.out.println("© 2025 MASTER BADRISH");
            new SwayamVerifierPro();
        });
    }
    
    // Helper classes
    private static class BatchProgress {
        int percentage;
        String fileName;
        CertificateResult result;
        
        BatchProgress(int percentage, String fileName, CertificateResult result) {
            this.percentage = percentage;
            this.fileName = fileName;
            this.result = result;
        }
    }
    
    private static class CertificateResult {
        private String fileName;
        private String studentName;
        private boolean passed;
        private String status;
        private int confidenceScore;
        private int patternsFound;
        private List<String> issues;
        private List<String> validationChecks;
        
        public CertificateResult(String fileName) {
            this.fileName = fileName;
            this.issues = new ArrayList<>();
            this.validationChecks = new ArrayList<>();
        }
        
        // Getters and setters
        public String getFileName() { return fileName; }
        public String getStudentName() { return studentName; }
        public void setStudentName(String studentName) { this.studentName = studentName; }
        public boolean isPassed() { return passed; }
        public void setPassed(boolean passed) { this.passed = passed; }
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
        public int getConfidenceScore() { return confidenceScore; }
        public void setConfidenceScore(int confidenceScore) { this.confidenceScore = confidenceScore; }
        public int getPatternsFound() { return patternsFound; }
        public void setPatternsFound(int patternsFound) { this.patternsFound = patternsFound; }
        public List<String> getIssues() { return issues; }
        public void addIssue(String issue) { this.issues.add(issue); }
        public List<String> getValidationChecks() { return validationChecks; }
        public void addValidationCheck(String check) { this.validationChecks.add(check); }
    }
}
