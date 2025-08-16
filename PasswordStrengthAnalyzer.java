import java.util.*;
import java.util.regex.*;
import java.io.Console;

/**
 * Password Strength Analyzer (Java)
 * - Console app
 * - No external libraries
 * - Clear scoring + entropy + suggestions
 *
 * Compile: javac PasswordStrengthAnalyzer.java
 * Run:     java PasswordStrengthAnalyzer
 * Or:      java PasswordStrengthAnalyzer "YourPassword123!"
 */
public class PasswordStrengthAnalyzer {

    // ======= Config =======
    private static final Set<String> COMMON_WORDS = new HashSet<>(Arrays.asList(
            "password", "qwerty", "admin", "welcome", "india", "iloveyou", "letmein", "abc123", "monkey", "dragon"
    ));

    // Treat these characters as "specials" for pool sizing
    // (rough count ~32–33 printable punctuation chars)
    private static final String SPECIALS = "!@#$%^&*()_+-={}[]|:;\"'<>,.?/`~\\";
    // ======================

    public enum StrengthLevel {
        VERY_WEAK, WEAK, FAIR, STRONG, VERY_STRONG
    }

    public static class AnalysisResult {
        public final String password;
        public final int score; // 0..20
        public final StrengthLevel level;
        public final double entropyBits;
        public final Map<String, Boolean> checks;
        public final List<String> suggestions;

        AnalysisResult(String password, int score, StrengthLevel level, double entropyBits,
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
        String pwd;

        if (args.length > 0) {
            pwd = args[0];
        } else {
            Console console = System.console();
            if (console != null) {
                char[] arr = console.readPassword("Enter password to analyze (input hidden): ");
                pwd = new String(arr);
            } else {
                // Fallback if console is unavailable (e.g., some IDEs)
                System.out.print("Enter password to analyze: ");
                Scanner sc = new Scanner(System.in);
                pwd = sc.nextLine();
            }
        }

        AnalysisResult result = analyze(pwd);
        printReport(result);
    }

    public static AnalysisResult analyze(String password) {
        if (password == null) password = "";
        String pwd = password.trim();

        // Checks
        boolean hasLower = Pattern.compile("[a-z]").matcher(pwd).find();
        boolean hasUpper = Pattern.compile("[A-Z]").matcher(pwd).find();
        boolean hasDigit = Pattern.compile("[0-9]").matcher(pwd).find();
        boolean hasSpecial = Pattern.compile("[" + Pattern.quote(SPECIALS) + "]").matcher(pwd).find();
        boolean hasOnlyOneCategory = onlyOneCategory(hasLower, hasUpper, hasDigit, hasSpecial);

        boolean hasSequence = containsAscendingSequence(pwd, 3);
        boolean hasRepeatRun = Pattern.compile("(.)\\1{2,}").matcher(pwd).find(); // 3+ same chars in a row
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
        // else +0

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

        StrengthLevel level = mapToLevel(score);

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

    private static StrengthLevel mapToLevel(int score) {
        if (score <= 4) return StrengthLevel.VERY_WEAK;
        if (score <= 8) return StrengthLevel.WEAK;
        if (score <= 12) return StrengthLevel.FAIR;
        if (score <= 16) return StrengthLevel.STRONG;
        return StrengthLevel.VERY_STRONG;
    }

    private static List<String> buildSuggestions(
            int length, boolean hasLower, boolean hasUpper, boolean hasDigit, boolean hasSpecial,
            boolean hasSequence, boolean hasRepeatRun, boolean containsCommonWord,
            boolean hasOnlyOneCategory, double entropyBits
    ) {
        List<String> tips = new ArrayList<>();

        if (length < 12) tips.add("Increase length to at least 12–16 characters.");
        if (!hasLower) tips.add("Add lowercase letters.");
        if (!hasUpper) tips.add("Add uppercase letters.");
        if (!hasDigit) tips.add("Add digits.");
        if (!hasSpecial) tips.add("Add special characters.");
        if (hasSequence) tips.add("Avoid sequences like 'abcd' or '1234'.");
        if (hasRepeatRun) tips.add("Avoid repeating the same character 3+ times in a row.");
        if (containsCommonWord) tips.add("Remove common words like 'password', 'admin', or personal info.");
        if (hasOnlyOneCategory) tips.add("Mix character types; don't stick to a single category.");
        if (entropyBits < 60) tips.add("Aim for higher entropy by mixing categories and increasing length.");

        if (tips.isEmpty()) tips.add("Looks good! Keep using a unique password per site.");
        return tips;
    }

    private static boolean onlyOneCategory(boolean lower, boolean upper, boolean digit, boolean special) {
        int count = 0;
        if (lower) count++;
        if (upper) count++;
        if (digit) count++;
        if (special) count++;
        return count == 1; // exactly one category used
    }

    private static boolean containsAscendingSequence(String s, int minLen) {
        if (s == null || s.length() < minLen) return false;

        // check for alphabetic and numeric ascending sequences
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

    private static boolean containsCommonWord(String s, Set<String> common) {
        if (s == null || s.isEmpty()) return false;
        String lower = s.toLowerCase(Locale.ROOT);
        for (String w : common) {
            if (lower.contains(w)) return true;
        }
        return false;
    }

    private static int estimatePoolSize(boolean lower, boolean upper, boolean digit, boolean special) {
        int pool = 0;
        if (lower) pool += 26;
        if (upper) pool += 26;
        if (digit) pool += 10;
        if (special) pool += Math.max(10, SPECIALS.length()); // conservative
        return pool;
    }

    private static double log2(double x) {
        return Math.log(x) / Math.log(2.0);
    }

    private static double round(double val, int places) {
        double p = Math.pow(10, places);
        return Math.round(val * p) / p;
    }

    private static void printReport(AnalysisResult r) {
        System.out.println("\n=== Password Strength Report ===");
        System.out.println("Score (0–20): " + r.score);
        System.out.println("Level       : " + r.level);
        System.out.println("Entropy     : " + r.entropyBits + " bits");
        System.out.println("\nChecks:");
        r.checks.forEach((k, v) -> System.out.println(" - " + k + ": " + (v ? "Yes" : "No")));
        System.out.println("\nSuggestions:");
        for (String s : r.suggestions) System.out.println(" - " + s);
        System.out.println("\n(Keep this report screenshot as proof.)");
    }
}
