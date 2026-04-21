import java.util.Objects;
import java.util.Scanner;

public class Login {

    String email;
    int password;

    Login(String email, int password){
        this.email = email;
        this.password = password;
    }

    public boolean checkAccount(Scanner scanner){

        boolean isLoggedIn = false;

        System.out.println("Please Login");

        while(!isLoggedIn) {
            System.out.print("Enter your Email: ");
            String email = scanner.nextLine();


            System.out.print("Enter your password: ");
            int password = scanner.nextInt();
            scanner.nextLine();

            if(Objects.equals(email, this.email) && password == this.password){
                isLoggedIn = true;
                System.out.println("Login successful!");
            }
            else {
                System.out.println("Wrong email or password. Please Try again!");
            }

        }

        return true;

    }

}
