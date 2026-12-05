package passwordstrengthchecker;

import java.security.SecureRandom;

public class PasswordGen {
    public static String GeneratePassword() {
        SecureRandom rng = new SecureRandom();
        char digit = CharLists.digits[rng.nextInt(CharLists.digits.length)];
        char lowercase = CharLists.lowercase[rng.nextInt(CharLists.lowercase.length)];
        char uppercase = CharLists.uppercase[rng.nextInt(CharLists.uppercase.length)];
        char special = CharLists.special[rng.nextInt(CharLists.special.length)];
        StringBuilder passwordBuilder = new StringBuilder();
        passwordBuilder.append(digit);
        passwordBuilder.append(lowercase);
        passwordBuilder.append(uppercase);
        passwordBuilder.append(special);
        String charset = new String(CharLists.lowercase) +
                new String(CharLists.uppercase) +
                new String(CharLists.digits) +
                new String(CharLists.special);
        while (passwordBuilder.length() < 12) {
            int index = rng.nextInt(charset.length());

            passwordBuilder.append(
                    charset.charAt(index));
        }
        char[] chars = passwordBuilder.toString().toCharArray();

        for (int i = chars.length - 1; i > 0; i--) {

            int j = rng.nextInt(i + 1);

            char temp = chars[i];
            chars[i] = chars[j];
            chars[j] = temp;
        }
        return new String(chars);
    }
}
