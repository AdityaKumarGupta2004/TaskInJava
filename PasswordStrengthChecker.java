import java.util.Scanner;

public class PasswordStrengthChecker {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your password: ");
        String password = scanner.nextLine();

        int strength = checkPasswordStrength(password);
        String feedback = getFeedback(strength);

        System.out.println(feedback);
    }

    private static int checkPasswordStrength(String password) {
        int strength = 0;

        if (password.length() >= 8) {
            strength++;
        }
        if (password.matches(".*[A-Z].*")) {
            strength++;
        }
        if (password.matches(".*[a-z].*")) {
            strength++;
        }
        if (password.matches(".*\\d.*")) {
            strength++;
        }
        if (password.matches(".*[!@#$%^&*(),.?\":{}|<>].*")) {
            strength++;
        }

        return strength;
    }

    private static String getFeedback(int strength) {
        switch (strength) {
            case 5:
                return "Password strength: Very Strong";
            case 4:
                return "Password strength: Strong";
            case 3:
                return "Password strength: Medium";
            case 2:
                return "Password strength: Weak";
            default:
                return "Password strength: Very Weak";
        }
    }
}