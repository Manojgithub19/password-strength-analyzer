import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * Password Strength Analyzer GUI - Black & Yellow Style with iOS Animations
 * - Modern, minimalist design with rounded corners
 * - Black and yellow color scheme
 * - iOS-style animations and transitions
 * - Real-time password strength analysis (on button click)
 *
 * Compile: javac PasswordStrengthAnalyzerGUI.java
 * Run:     java PasswordStrengthAnalyzerGUI
 */
public class PasswordStrengthAnalyzerGUI extends JFrame {

    private JPasswordField passwordField;
    private JLabel titleLabel;
    private JLabel subtitleLabel;
    private JLabel strengthLabel;
    private JLabel scoreLabel;
    private JLabel entropyLabel;
    private JTextArea detailsArea;
    private JTextArea suggestionsArea;
    private JButton checkButton;
    private JPanel strengthBadge;
    private JPanel mainPanel;
    private JPanel resultsPanel;
    private JPanel detailsPanel;
    private JPanel suggestionsPanel;
    
    // Animation variables
    private Timer fadeTimer;
    private float fadeAlpha = 0.0f;
    private boolean isAnalyzing = false;
    
    // Black & Yellow color scheme
    private static final Color BACKGROUND_COLOR = new Color(18, 18, 18);
    private static final Color CARD_COLOR = new Color(28, 28, 28);
    private static final Color PRIMARY_COLOR = new Color(255, 215, 0); // Gold yellow
    private static final Color SECONDARY_COLOR = new Color(169, 169, 169); // Light gray
    private static final Color SUCCESS_COLOR = new Color(255, 215, 0); // Yellow for success
    private static final Color WARNING_COLOR = new Color(255, 165, 0); // Orange
    private static final Color DANGER_COLOR = new Color(255, 69, 0); // Red-orange
    private static final Color INPUT_BORDER = new Color(64, 64, 64);
    private static final Color INPUT_FOCUS = new Color(255, 215, 0);
    private static final Color TEXT_COLOR = new Color(255, 255, 255);
    
    // Configuration
    private static final Set<String> COMMON_WORDS = new HashSet<>(Arrays.asList(
            "password", "qwerty", "admin", "welcome", "india", "iloveyou", "letmein", "abc123", "monkey", "dragon"
    ));
    private static final String SPECIALS = "!@#$%^&*()_+-={}[]|:;\"'<>,.?/`~\\";

    public PasswordStrengthAnalyzerGUI() {
        setupFrame();
        createComponents();
        layoutComponents();
        setupEventHandlers();
        setupAnimations();
        setVisible(true);
    }

    private void setupFrame() {
        setTitle("Password Strength Analyzer");
        setSize(450, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);
        setMinimumSize(new Dimension(400, 600));
        
        // Set background
        getContentPane().setBackground(BACKGROUND_COLOR);
    }

    private void createComponents() {
        // Main panel with gradient background
        mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                
                // Create gradient background
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(18, 18, 18),
                    0, getHeight(), new Color(32, 32, 32)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
                g2d.dispose();
            }
        };
        mainPanel.setOpaque(false);
        
        // Title
        titleLabel = new JLabel("Password Strength");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(PRIMARY_COLOR);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        // Subtitle
        subtitleLabel = new JLabel("Analyze your password security");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        subtitleLabel.setForeground(SECONDARY_COLOR);
        subtitleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        // Password input field with rounded corners
        passwordField = new JPasswordField(20) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Draw rounded rectangle background
                g2d.setColor(CARD_COLOR);
                g2d.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 12, 12));
                
                // Draw border
                g2d.setColor(INPUT_BORDER);
                g2d.setStroke(new BasicStroke(1.5f));
                g2d.draw(new RoundRectangle2D.Float(0, 0, getWidth() - 1, getHeight() - 1, 12, 12));
                
                g2d.dispose();
                super.paintComponent(g);
            }
        };
        passwordField.setFont(new Font("Arial", Font.PLAIN, 16));
        passwordField.setForeground(TEXT_COLOR);
        passwordField.setCaretColor(PRIMARY_COLOR);
        passwordField.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));
        passwordField.setOpaque(false);
        
        // Check button with rounded corners and hover effect
        checkButton = new JButton("Check Strength") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Hover effect
                Color buttonColor = getModel().isPressed() ? PRIMARY_COLOR.darker() : 
                                  getModel().isRollover() ? PRIMARY_COLOR.brighter() : PRIMARY_COLOR;
                
                // Draw rounded rectangle background
                g2d.setColor(buttonColor);
                g2d.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 12, 12));
                
                // Draw text
                g2d.setColor(Color.BLACK);
                g2d.setFont(getFont());
                FontMetrics fm = g2d.getFontMetrics();
                int textX = (getWidth() - fm.stringWidth(getText())) / 2;
                int textY = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2d.drawString(getText(), textX, textY);
                
                g2d.dispose();
            }
        };
        checkButton.setFont(new Font("Arial", Font.BOLD, 16));
        checkButton.setForeground(Color.BLACK);
        checkButton.setBorder(BorderFactory.createEmptyBorder(12, 24, 12, 24));
        checkButton.setOpaque(false);
        checkButton.setContentAreaFilled(false);
        checkButton.setFocusPainted(false);
        
        // Strength badge
        strengthBadge = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                Color badgeColor = getBackground();
                g2d.setColor(badgeColor);
                g2d.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 20, 20));
                
                g2d.dispose();
            }
        };
        strengthBadge.setOpaque(false);
        strengthBadge.setPreferredSize(new Dimension(120, 40));
        
        // Strength label
        strengthLabel = new JLabel("Very Weak");
        strengthLabel.setFont(new Font("Arial", Font.BOLD, 14));
        strengthLabel.setForeground(Color.BLACK);
        strengthLabel.setHorizontalAlignment(SwingConstants.CENTER);
        strengthBadge.add(strengthLabel);
        
        // Score label
        scoreLabel = new JLabel("Score: 0/20");
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 18));
        scoreLabel.setForeground(PRIMARY_COLOR);
        scoreLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        // Entropy label
        entropyLabel = new JLabel("Entropy: 0.0 bits");
        entropyLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        entropyLabel.setForeground(SECONDARY_COLOR);
        entropyLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        // Details area with rounded corners
        detailsArea = new JTextArea(6, 30);
        detailsArea.setEditable(false);
        detailsArea.setFont(new Font("Arial", Font.PLAIN, 12));
        detailsArea.setBackground(CARD_COLOR);
        detailsArea.setForeground(TEXT_COLOR);
        detailsArea.setCaretColor(PRIMARY_COLOR);
        detailsArea.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        detailsArea.setLineWrap(true);
        detailsArea.setWrapStyleWord(true);
        
        // Suggestions area with rounded corners
        suggestionsArea = new JTextArea(4, 30);
        suggestionsArea.setEditable(false);
        suggestionsArea.setFont(new Font("Arial", Font.PLAIN, 12));
        suggestionsArea.setBackground(CARD_COLOR);
        suggestionsArea.setForeground(TEXT_COLOR);
        suggestionsArea.setCaretColor(PRIMARY_COLOR);
        suggestionsArea.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        suggestionsArea.setLineWrap(true);
        suggestionsArea.setWrapStyleWord(true);
    }

    private void layoutComponents() {
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(32, 24, 32, 24));
        
        // Title section - Fixed centering
        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setOpaque(false);
        titlePanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        titlePanel.add(titleLabel);
        titlePanel.add(Box.createVerticalStrut(8));
        titlePanel.add(subtitleLabel);
        titlePanel.add(Box.createVerticalStrut(32));
        
        // Input section
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new BoxLayout(inputPanel, BoxLayout.Y_AXIS));
        inputPanel.setOpaque(false);
        inputPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        passwordField.setAlignmentX(Component.CENTER_ALIGNMENT);
        checkButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        inputPanel.add(passwordField);
        inputPanel.add(Box.createVerticalStrut(16));
        inputPanel.add(checkButton);
        inputPanel.add(Box.createVerticalStrut(24));
        
        // Results section
        resultsPanel = new JPanel();
        resultsPanel.setLayout(new BoxLayout(resultsPanel, BoxLayout.Y_AXIS));
        resultsPanel.setOpaque(false);
        resultsPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        strengthBadge.setAlignmentX(Component.CENTER_ALIGNMENT);
        scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        entropyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        resultsPanel.add(strengthBadge);
        resultsPanel.add(Box.createVerticalStrut(12));
        resultsPanel.add(scoreLabel);
        resultsPanel.add(Box.createVerticalStrut(8));
        resultsPanel.add(entropyLabel);
        resultsPanel.add(Box.createVerticalStrut(24));
        
        // Details section
        detailsPanel = createCardPanel("Analysis Details", detailsArea);
        detailsPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        detailsPanel.add(Box.createVerticalStrut(16));
        
        // Suggestions section
        suggestionsPanel = createCardPanel("Suggestions", suggestionsArea);
        suggestionsPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Add all components
        mainPanel.add(titlePanel);
        mainPanel.add(inputPanel);
        mainPanel.add(resultsPanel);
        mainPanel.add(detailsPanel);
        mainPanel.add(suggestionsPanel);
        
        add(mainPanel);
    }
    
    private JPanel createCardPanel(String title, JComponent content) {
        JPanel cardPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Draw rounded rectangle background
                g2d.setColor(CARD_COLOR);
                g2d.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 16, 16));
                
                // Draw subtle shadow
                g2d.setColor(new Color(0, 0, 0, 40));
                g2d.fill(new RoundRectangle2D.Float(2, 2, getWidth() - 4, getHeight() - 4, 16, 16));
                
                g2d.dispose();
            }
        };
        cardPanel.setLayout(new BorderLayout());
        cardPanel.setOpaque(false);
        cardPanel.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        
        // Title
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        titleLabel.setForeground(PRIMARY_COLOR);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));
        
        // Content with rounded corners
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setOpaque(false);
        contentPanel.add(content, BorderLayout.CENTER);
        
        cardPanel.add(titleLabel, BorderLayout.NORTH);
        cardPanel.add(contentPanel, BorderLayout.CENTER);
        
        return cardPanel;
    }

    private void setupEventHandlers() {
        // Only analyze on button click, not on typing
        checkButton.addActionListener(e -> {
            if (!isAnalyzing) {
                startAnalysis();
            }
        });
        
        // Focus effects for input field
        passwordField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                passwordField.repaint();
            }
            
            @Override
            public void focusLost(FocusEvent e) {
                passwordField.repaint();
            }
        });
    }
    
    private void setupAnimations() {
        // Initialize fade timer for smooth transitions
        fadeTimer = new Timer(16, e -> {
            if (isAnalyzing) {
                fadeAlpha += 0.1f;
                if (fadeAlpha >= 1.0f) {
                    fadeAlpha = 1.0f;
                    fadeTimer.stop();
                    isAnalyzing = false;
                }
            } else {
                fadeAlpha -= 0.1f;
                if (fadeAlpha <= 0.0f) {
                    fadeAlpha = 0.0f;
                    fadeTimer.stop();
                }
            }
            repaint();
        });
        
        // Initially hide results
        fadeAlpha = 0.0f;
    }
    
    private void startAnalysis() {
        isAnalyzing = true;
        fadeAlpha = 0.0f;
        
        // Change button text to show loading
        checkButton.setText("Analyzing...");
        checkButton.setEnabled(false);
        
        // Simulate analysis delay for better UX
        Timer analysisTimer = new Timer(800, e -> {
            String password = new String(passwordField.getPassword());
            AnalysisResult result = performAnalysis(password);
            updateUI(result);
            
            // Start fade in animation
            fadeTimer.start();
            
            // Reset button
            checkButton.setText("Check Strength");
            checkButton.setEnabled(true);
            
            ((Timer)e.getSource()).stop();
        });
        analysisTimer.setRepeats(false);
        analysisTimer.start();
    }

    private AnalysisResult performAnalysis(String password) {
        if (password == null) password = "";
        String pwd = password.trim();

        // Checks
        boolean hasLower = Pattern.compile("[a-z]").matcher(pwd).find();
        boolean hasUpper = Pattern.compile("[A-Z]").matcher(pwd).find();
        boolean hasDigit = Pattern.compile("[0-9]").matcher(pwd).find();
        boolean hasSpecial = Pattern.compile("[" + Pattern.quote(SPECIALS) + "]").matcher(pwd).find();
        boolean hasOnlyOneCategory = onlyOneCategory(hasLower, hasUpper, hasDigit, hasSpecial);

        boolean hasSequence = containsAscendingSequence(pwd, 3);
        boolean hasRepeatRun = Pattern.compile("(.)\\1{2,}").matcher(pwd).find();
        boolean containsCommonWord = containsCommonWord(pwd, COMMON_WORDS);

        int length = pwd.length();
        int poolSize = estimatePoolSize(hasLower, hasUpper, hasDigit, hasSpecial);
        double entropyBits = (length > 0 && poolSize > 0) ? length * log2(poolSize) : 0.0;

        int score = 0;

        // Length points (max 8)
        if (length >= 19) score += 8;
        else if (length >= 15) score += 6;
        else if (length >= 11) score += 4;
        else if (length >= 8) score += 2;

        // Diversity (max 4)
        if (hasLower) score++;
        if (hasUpper) score++;
        if (hasDigit) score++;
        if (hasSpecial) score++;

        // Entropy bonus (max 4)
        if (entropyBits >= 80) score += 4;
        else if (entropyBits >= 60) score += 2;

        // Penalties
        if (containsCommonWord) score -= 4;
        if (hasSequence) score -= 2;
        if (hasRepeatRun) score -= 2;
        if (hasOnlyOneCategory) score -= 3;

        // Clamp 0..20
        score = Math.max(0, Math.min(20, score));

        String level = mapToLevel(score);
        
        Map<String, Boolean> checks = new LinkedHashMap<>();
        checks.put("Has lowercase", hasLower);
        checks.put("Has uppercase", hasUpper);
        checks.put("Has digit", hasDigit);
        checks.put("Has special", hasSpecial);
        checks.put("Contains ascending sequence (len≥3)", hasSequence);
        checks.put("Contains repeated run (3+ same chars)", hasRepeatRun);
        checks.put("Contains common word", containsCommonWord);
        checks.put("Only one character category", hasOnlyOneCategory);

        List<String> suggestions = buildSuggestions(length, hasLower, hasUpper, hasDigit, hasSpecial,
                                                    hasSequence, hasRepeatRun, containsCommonWord,
                                                    hasOnlyOneCategory, entropyBits);

        return new AnalysisResult(password, score, level, round(entropyBits, 2), checks, suggestions);
    }

    private void updateUI(AnalysisResult result) {
        // Update score
        scoreLabel.setText("Score: " + result.score + "/20");
        
        // Update strength badge
        updateStrengthBadge(result.score, result.level);
        
        // Update entropy
        entropyLabel.setText("Entropy: " + result.entropyBits + " bits");
        
        // Update details
        StringBuilder details = new StringBuilder();
        details.append("Password Length: ").append(result.password.length()).append(" characters\n\n");
        details.append("Security Checks:\n");
        result.checks.forEach((k, v) -> 
            details.append("  ").append(v ? "✓" : "✗").append(" ").append(k).append("\n"));
        detailsArea.setText(details.toString());
        
        // Update suggestions
        StringBuilder suggestions = new StringBuilder();
        for (String suggestion : result.suggestions) {
            suggestions.append("• ").append(suggestion).append("\n");
        }
        suggestionsArea.setText(suggestions.toString());
    }

    private void updateStrengthBadge(int score, String level) {
        Color badgeColor;
        if (score <= 4) {
            badgeColor = DANGER_COLOR; // Red-orange
        } else if (score <= 8) {
            badgeColor = WARNING_COLOR; // Orange
        } else if (score <= 12) {
            badgeColor = PRIMARY_COLOR; // Yellow
        } else if (score <= 16) {
            badgeColor = SUCCESS_COLOR; // Yellow
        } else {
            badgeColor = PRIMARY_COLOR; // Yellow
        }
        
        strengthBadge.setBackground(badgeColor);
        strengthLabel.setText(level);
        strengthBadge.repaint();
    }

    private String mapToLevel(int score) {
        if (score <= 4) return "Very Weak";
        if (score <= 8) return "Weak";
        if (score <= 12) return "Fair";
        if (score <= 16) return "Strong";
        return "Very Strong";
    }

    private List<String> buildSuggestions(
            int length, boolean hasLower, boolean hasUpper, boolean hasDigit, boolean hasSpecial,
            boolean hasSequence, boolean hasRepeatRun, boolean containsCommonWord,
            boolean hasOnlyOneCategory, double entropyBits
    ) {
        List<String> tips = new ArrayList<>();

        if (length < 12) tips.add("Increase length to at least 12–16 characters");
        if (!hasLower) tips.add("Add lowercase letters");
        if (!hasUpper) tips.add("Add uppercase letters");
        if (!hasDigit) tips.add("Add digits");
        if (!hasSpecial) tips.add("Add special characters");
        if (hasSequence) tips.add("Avoid sequences like 'abcd' or '1234'");
        if (hasRepeatRun) tips.add("Avoid repeating the same character 3+ times in a row");
        if (containsCommonWord) tips.add("Remove common words like 'password', 'admin', or personal info");
        if (hasOnlyOneCategory) tips.add("Mix character types; don't stick to a single category");
        if (entropyBits < 60) tips.add("Aim for higher entropy by mixing categories and increasing length");

        if (tips.isEmpty()) tips.add("Looks good! Keep using a unique password per site");
        return tips;
    }

    private boolean onlyOneCategory(boolean lower, boolean upper, boolean digit, boolean special) {
        int count = 0;
        if (lower) count++;
        if (upper) count++;
        if (digit) count++;
        if (special) count++;
        return count == 1;
    }

    private boolean containsAscendingSequence(String s, int minLen) {
        if (s == null || s.length() < minLen) return false;
        int run = 1;
        for (int i = 1; i < s.length(); i++) {
            char prev = s.charAt(i - 1);
            char curr = s.charAt(i);
            if (curr == prev + 1) {
                run++;
                if (run >= minLen) return true;
            } else {
                run = 1;
            }
        }
        return false;
    }

    private boolean containsCommonWord(String s, Set<String> common) {
        if (s == null || s.isEmpty()) return false;
        String lower = s.toLowerCase(Locale.ROOT);
        for (String w : common) {
            if (lower.contains(w)) return true;
        }
        return false;
    }

    private int estimatePoolSize(boolean lower, boolean upper, boolean digit, boolean special) {
        int pool = 0;
        if (lower) pool += 26;
        if (upper) pool += 26;
        if (digit) pool += 10;
        if (special) pool += Math.max(10, SPECIALS.length());
        return pool;
    }

    private double log2(double x) {
        return Math.log(x) / Math.log(2.0);
    }

    private double round(double val, int places) {
        double p = Math.pow(10, places);
        return Math.round(val * p) / p;
    }

    // Analysis result class for GUI
    private static class AnalysisResult {
        public final String password;
        public final int score;
        public final String level;
        public final double entropyBits;
        public final Map<String, Boolean> checks;
        public final List<String> suggestions;

        AnalysisResult(String password, int score, String level, double entropyBits,
                       Map<String, Boolean> checks, List<String> suggestions) {
            this.password = password;
            this.score = score;
            this.level = level;
            this.entropyBits = entropyBits;
            this.checks = checks;
            this.suggestions = suggestions;
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Fall back to default look and feel
        }
        
        SwingUtilities.invokeLater(() -> new PasswordStrengthAnalyzerGUI());
    }
}
