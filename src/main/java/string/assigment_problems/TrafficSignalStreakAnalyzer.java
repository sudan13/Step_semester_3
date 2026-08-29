package string.assigment_problems;

public class TrafficSignalStreakAnalyzer {

    public static void findLongestStreak(String signalLog) {
        char longestStreakChar = signalLog.charAt(0);
        int longestStreakLength = 1;

        char currentChar = signalLog.charAt(0);
        int currentStreakLength = 1;

        for (int i = 1; i < signalLog.length(); i++) {
            if (signalLog.charAt(i) == currentChar) {
                currentStreakLength++;
            } else {
                currentChar = signalLog.charAt(i);
                currentStreakLength = 1;
            }

            if (currentStreakLength > longestStreakLength) {
                longestStreakLength = currentStreakLength;
                longestStreakChar = currentChar;
            }
        }

        System.out.println("Longest Streak: '" + longestStreakChar + "' repeated " + longestStreakLength + " times");
    }

    public static void main(String[] args) {
        findLongestStreak("RRGGGYRR");
        findLongestStreak("RRRRYYGG");
    }
}
