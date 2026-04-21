import java.util.Scanner;

public class BankActions {

    public void showBalance(double balance) {
        System.out.println("******************");
        System.out.println("Your balance is: ");
        System.out.println("$" + balance);
        System.out.println("******************");
    }
    public double withDraw(double balance, Scanner scanner){

        double withdrawAmount;

        System.out.println("*******************************************");
        System.out.print("Enter The Amount you would like to withdraw: ");
        withdrawAmount = scanner.nextDouble();

        if (withdrawAmount <= 0 ){
            System.out.println("Withdraw amount must be greater than 0!");
            System.out.println("*******************************************");
        }
        else if (withdrawAmount > balance){
            System.out.println("Not enough balance!");
            System.out.println("*******************************************");
        }
        else if (withdrawAmount < balance) {
            balance -= withdrawAmount;
            System.out.println("Successful Withdraw!");
            System.out.println("*******************************************");
        }

        return balance;
    }
    public double topUp(double balance, Scanner scanner){

        double topUpAmount;

        System.out.println("************************************");
        System.out.print("Enter the amount you want to Top up: ");
        topUpAmount = scanner.nextDouble();

        if (topUpAmount <= 0) {
            System.out.println("Top Up amount must be greater than 0!");
            System.out.println("************************************");
        }
        else{
            balance += topUpAmount;
            System.out.println("Successful Top Up!");
            System.out.println("************************************");
        }

        return balance;
    }
}
