package string.class_problems;

import java.util.HashMap;

public class FirstNonRepeatingChar {

    public static Character findFirstNonRepeatingChar(String text) {
        HashMap<Character, Integer> frequencyMap = new HashMap<>();

        for (char c : text.toCharArray()) {
            frequencyMap.put(c, frequencyMap.getOrDefault(c, 0) + 1);
        }

        for (char c : text.toCharArray()) {
            if (frequencyMap.get(c) == 1) {
                return c;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        String inputText = "swiss";
        Character result = findFirstNonRepeatingChar(inputText);

        if (result != null) {
            System.out.println("First Non-Repeating Character: '" + result + "'");
        } else {
            System.out.println("No Non-Repeating Character Found");
        }
    }
}
