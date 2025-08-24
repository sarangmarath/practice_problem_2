import java.util.*;

public class StringManipulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String input = sc.nextLine();

        // 1. trim()
        String trimmed = input.trim();
        System.out.println("Trimmed: " + trimmed);

        // 2. replace() - spaces -> underscores
        System.out.println("Underscores: " + trimmed.replace(" ", "_"));

        // 3. replaceAll() - remove digits
        System.out.println("No digits: " + trimmed.replaceAll("[0-9]", ""));

        // 4. split() - words
        String[] words = trimmed.split(" ");
        System.out.println("Words: " + Arrays.toString(words));

        // 5. join()
        System.out.println("Joined with | : " + String.join(" | ", words));

        // Extra methods
        System.out.println("No punctuation: " + removePunctuation(trimmed));
        System.out.println("Capitalized: " + capitalizeWords(trimmed));
        System.out.println("Reversed words: " + reverseWordOrder(trimmed));
        countWordFrequency(trimmed);

        sc.close();
    }

    public static String removePunctuation(String text) {
        return text.replaceAll("\\p{Punct}", "");
    }

    public static String capitalizeWords(String text) {
        String[] words = text.split(" ");
        StringBuilder sb = new StringBuilder();
        for (String w : words) {
            if (w.length() > 0)
                sb.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1)).append(" ");
        }
        return sb.toString().trim();
    }

    public static String reverseWordOrder(String text) {
        String[] words = text.split(" ");
        Collections.reverse(Arrays.asList(words));
        return String.join(" ", words);
    }

    public static void countWordFrequency(String text) {
        String[] words = text.toLowerCase().split(" ");
        HashMap<String, Integer> map = new HashMap<>();
        for (String w : words) {
            map.put(w, map.getOrDefault(w, 0) + 1);
        }
        System.out.println("Word Frequency: " + map);
    }
}
