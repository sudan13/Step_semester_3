package string.class_problems;

public class MaskedPhoneNumberFormatter {

    public static String maskPhoneNumber(String phone) {
        if (phone.length() != 10 || !phone.chars().allMatch(Character::isDigit)) {
            return "Invalid phone number";
        }

        String lastFourDigits = phone.substring(phone.length() - 4);

        StringBuilder maskedNumber = new StringBuilder("XXXXXX");
        maskedNumber.append("-").append(lastFourDigits);

        return maskedNumber.toString();
    }

    public static void main(String[] args) {
        System.out.println(maskPhoneNumber("9876543210"));
        System.out.println(maskPhoneNumber("98765"));
    }
}
