package passwordstrengthchecker;

public class StrengthCalculator {

    public static int CalculateStrength(String password) {

        if (password == null || password.isEmpty()) {
            return 0;
        }

        boolean lower = false;
        boolean upper = false;
        boolean digit = false;
        boolean symbol = false;

        for (char c : password.toCharArray()) {

            if (Character.isLowerCase(c)) {
                lower = true;
            } else if (Character.isUpperCase(c)) {
                upper = true;
            } else if (Character.isDigit(c)) {
                digit = true;
            } else {
                symbol = true;
            }

        }

        double pool = 0;

        if (lower) pool += 26;
        if (upper) pool += 26;
        if (digit) pool += 10;
        if (symbol) pool += 32.5;

        double entropyBits =
                password.length() *
                (Math.log(pool) / Math.log(2));

        int score = (int)Math.round(
                Math.min(100, entropyBits)
        );

        String normalized =
                password.toLowerCase()
                        .replace('@', 'a')
                        .replace('0', 'o')
                        .replace('1', 'i')
                        .replace('3', 'e')
                        .replace('4', 'a')
                        .replace('5', 's')
                        .replace('7', 't')
                        .replace('$', 's');
        int scoreClampMod = 0;
        Boolean hasWordlistWord = false;

        for (String word : Wordlist.commonWords) {

            if (normalized.contains(
                    word.toLowerCase())) {
                scoreClampMod++;
                hasWordlistWord = true;
            }

        }

        if (hasWordlistWord) {
            score = Math.min(score, 28 - (int) Math.ceil(scoreClampMod / 2.0));
        }

        if (score < 0) {
            score = 0;
        }

        if (score > 100) {
            score = 100;
        }

        return score;
    }

}