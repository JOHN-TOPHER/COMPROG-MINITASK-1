import java.util.Scanner;

public class  Minitask1{

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Ask the user to enter a password
        System.out.print("Enter a password: ");
        String password = input.nextLine();

        // 5 conditions
        boolean hasUppercase = false;
        boolean hasLowercase = false;
        boolean hasDigit = false;
        boolean hasSpecialChar = false;
        boolean validLength = false;

        // Condition 1: Hanggang 8
        if (password.length() >= 8) {
            validLength = true;
        }

        // Condition 2: May malaking Letters
        if (password.matches(".*[A-Z].*")) {
            hasUppercase = true;
        }

        // Condition 3: May maliit na Letters
        if (password.matches(".*[a-z].*")) {
            hasLowercase = true;
        }

        // Condition 4: May Numbers
        if (password.matches(".*\\d.*")) {
            hasDigit = true;
        }


        if (password.matches(".*[!@#$%^&*()-+=].*")) {
            hasSpecialChar = true;
        }
       

        // Decision: Kapag na meet yung Limang Condition mag Vavalid, kapag hindi Invalid 
        if (validLength && hasUppercase && hasLowercase && hasDigit && hasSpecialChar) {
            System.out.println("Password is valid: YES");
        } else {
            System.out.println("Password is invalid: NO");
        }

        input.close();
    }
}
