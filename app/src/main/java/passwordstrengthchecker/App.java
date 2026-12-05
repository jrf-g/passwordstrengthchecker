package passwordstrengthchecker;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner keyboardScanner = new Scanner(System.in);
        System.out.printf(UiText.promptfmt, UiText.pwdprompt);
        String password = keyboardScanner.nextLine();
        System.out.println(StrengthCalculator.CalculateStrength(password));
        System.out.printf(UiText.keypairfmt, UiText.betterpwdmsg, PasswordGen.GeneratePassword());
        keyboardScanner.close();
    }
}
