import java.util.Objects;
import java.util.Scanner;

public class BankActions {

    private double balance = 50.25;
    private final Scanner scanner;

    String email;
    int password;

    BankActions(Scanner scanner, String email, int password){
        this.scanner = scanner;
        this.email = email;
        this.password = password;
    }

    public boolean isAuthenticated(){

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
    public void showBalance() {
        System.out.println("******************");
        System.out.println("Your balance is: ");
        System.out.println("$" + this.balance);
        System.out.println("******************");
    }
    public double withDraw(){

        double withdrawAmount;

        System.out.println("*******************************************");
        System.out.print("Enter The Amount you would like to withdraw: ");
        withdrawAmount = scanner.nextDouble();

        if (withdrawAmount <= 0 ){
            System.out.println("Withdraw amount must be greater than 0!");
            System.out.println("*******************************************");
        }
        else if (withdrawAmount > this.balance){
            System.out.println("Not enough balance!");
            System.out.println("*******************************************");
        }
        else if (withdrawAmount < this.balance) {
            this.balance -= withdrawAmount;
            System.out.println("Successful Withdraw!");
            System.out.println("*******************************************");
        }

        return this.balance;
    }
    public double topUp(){

        double topUpAmount;

        System.out.println("************************************");
        System.out.print("Enter the amount you want to Top up: ");
        topUpAmount = scanner.nextDouble();

        if (topUpAmount <= 0) {
            System.out.println("Top Up amount must be greater than 0!");
            System.out.println("************************************");
        }
        else{
            this.balance += topUpAmount;
            System.out.println("Successful Top Up!");
            System.out.println("************************************");
        }

        return this.balance;
    }

}
