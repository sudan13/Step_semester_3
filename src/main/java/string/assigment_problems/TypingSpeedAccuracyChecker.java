package string.assigment_problems;

public class TypingSpeedAccuracyChecker {

    public static void checkTypingAccuracy(String original, String typed) {
        try {
            if (original.length() != typed.length()) {
                throw new IllegalArgumentException("Original and typed text must be the same length.");
            }

            int matchedCount = 0;
            int firstMismatchPosition = -1;

            for (int i = 0; i < original.length(); i++) {
                if (original.charAt(i) == typed.charAt(i)) {
                    matchedCount++;
                } else if (firstMismatchPosition == -1) {
                    firstMismatchPosition = i + 1;
                }
            }

            double accuracy = (matchedCount * 100.0) / original.length();

            System.out.print("Matched: " + matchedCount + "/" + original.length() +
                    " | Accuracy: " + String.format("%.2f", accuracy) + "%");

            if (firstMismatchPosition == -1) {
                System.out.println(" | No Mismatches");
            } else {
                System.out.println(" | First Mismatch at position " + firstMismatchPosition +
                        " ('" + original.charAt(firstMismatchPosition - 1) + "' vs '" +
                        typed.charAt(firstMismatchPosition - 1) + "')");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        checkTypingAccuracy("hello world", "hello worlt");
        checkTypingAccuracy("coding", "coding");
    }
}
