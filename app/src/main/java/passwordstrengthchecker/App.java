package passwordstrengthchecker;

import java.util.Scanner;
import org.apache.commons.cli.*;

public class App {
    public static void main(String[] args) {
        Options argParserOptions = new Options();
        argParserOptions.addOption("m", "no-mask", false, "Do not mask the password.");
        argParserOptions.addOption("g", "gen", false, "Generate a stronger password.");
        Boolean noMasking = false;
        Boolean generate = false;
        try {
            CommandLine cmd = new DefaultParser().parse(argParserOptions, args);
            if (cmd.hasOption("no-mask")) {
                noMasking = true;
            }
            if (cmd.hasOption("gen")) {
                generate = true;
            }
        } catch (Exception e) {
            System.err.println("");
            System.exit(1);
        }
        // ---------------------------------------------------------------------------------------------------------------------------------------------------//
        Scanner keyboardScanner = new Scanner(System.in);
        System.out.printf(UiText.promptfmt, UiText.pwdprompt);
        String password = "";
        if (noMasking) {
            password = keyboardScanner.nextLine();
        } else {
            password = new String(System.console().readPassword(""));
        }
        System.out.println(StrengthCalculator.CalculateStrength(password));
        if (generate) {
            System.out.printf(UiText.keypairfmt, UiText.betterpwdmsg, PasswordGen.GeneratePassword());
        }
        keyboardScanner.close();
    }
}
