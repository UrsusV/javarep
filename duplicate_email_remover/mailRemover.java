//duplicate email remover for subscription emails

import java.util.HashSet;
import java.util.Arrays;
import java.util.Scanner;
import java.util.regex.Pattern;

public class mailRemover {

    private static final Pattern EMAIL_PATTERN = 
        Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    private static HashSet<String> emails = new HashSet<>(Arrays.asList(
        "test3@test.com", "test1@test.com", "test2@test.com"
    ));

    public static void main(String[] args) {
        String mail = "";
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Enter your email: ");
            mail = scanner.nextLine().trim();

            if (emails.contains(mail)) {
                System.out.println("This email is already in the subscription list!");
                System.out.println("Please enter a different email");
                continue;
            }
            
            if (mail == null || !EMAIL_PATTERN.matcher(mail).matches()) {
                System.out.println("Invalid email format");
                System.out.println("Please enter a valid email");
                continue;
            }
            
       
            System.out.println("Valid email");
            break;
        }
        
        scanner.close();

        emails.add(mail);
        System.out.println("Email added successfully");
        System.out.println("Emails: " + emails);


    }

}