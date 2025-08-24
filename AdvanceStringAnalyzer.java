import java.util.Scanner;

public class AdvanceStringAnalyzer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== ADVANCED STRING ANALYZER ===");
        System.out.print("Enter first string: ");
        String str1 = scanner.nextLine();
        System.out.print("Enter second string: ");
        String str2 = scanner.nextLine();

        performAllComparisons(str1, str2);
        System.out.println("Similarity: " + calculateSimilarity(str1, str2) + "%");
        analyzeMemoryUsage(str1, str2);

        String[] inputs = {"Hello", "World", "Java", "Strings"};
        System.out.println("Optimized processing: " + optimizedStringProcessing(inputs));

        demonstrateStringIntern();
        scanner.close();
    }

    public static double calculateSimilarity(String str1, String str2) {
        int len1 = str1.length(), len2 = str2.length();
        int[][] dp = new int[len1 + 1][len2 + 1];

        for (int i = 0; i <= len1; i++) dp[i][0] = i;
        for (int j = 0; j <= len2; j++) dp[0][j] = j;

        for (int i = 1; i <= len1; i++) {
            for (int j = 1; j <= len2; j++) {
                int cost = (str1.charAt(i - 1) == str2.charAt(j - 1)) ? 0 : 1;
                dp[i][j] = Math.min(Math.min(
                        dp[i - 1][j] + 1,
                        dp[i][j - 1] + 1),
                        dp[i - 1][j - 1] + cost);
            }
        }
        int dist = dp[len1][len2];
        int maxLen = Math.max(len1, len2);
        return maxLen == 0 ? 100 : (100.0 * (maxLen - dist) / maxLen);
    }

    //Simplified comparison
    public static void performAllComparisons(String str1, String str2) {
        System.out.println("== : " + (str1 == str2));
        System.out.println("equals: " + str1.equals(str2));
        System.out.println("equalsIgnoreCase: " + str1.equalsIgnoreCase(str2));
        System.out.println("compareTo: " + str1.compareTo(str2));
        System.out.println("compareToIgnoreCase: " + str1.compareToIgnoreCase(str2));
    }

    // Short memory check
    public static void analyzeMemoryUsage(String... strings) {
        for (String s : strings) {
            System.out.println("Length: " + s.length() + " | Approx bytes: " + s.length() * 2);
        }
    }

    public static String optimizedStringProcessing(String[] inputs) {
        StringBuilder sb = new StringBuilder();
        for (String s : inputs) sb.append(s).append(" ");
        return sb.toString().trim();
    }

    public static void demonstrateStringIntern() {
        String a = new String("hello");
        String b = "hello";
        System.out.println("Before intern: " + (a == b));
        a = a.intern();
        System.out.println("After intern: " + (a == b));
    }
}
