import java.util.Scanner;

public class main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        BankActions bankActions = new BankActions();
        Login login = new Login("omar3434@gmail.com", 0000);
        login.checkAccount(scanner);

        double balance = 50.25;
        boolean isOpened = true;    

        System.out.println("-----------------");
        System.out.println("JAVA BANK PROGRAM");
        System.out.println("-----------------");

        while (isOpened) {
            System.out.println("----------------------------------");
            System.out.println("What Would You Like To Do?");
            System.out.println("----------------------------------");
            System.out.println("1)Show Balance");
            System.out.println("2)Withdraw Money");
            System.out.println("3)Top Up Your Balance");
            System.out.println("4)Exit");

            System.out.print("Enter Your Choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> bankActions.showBalance(balance);
                case 2 -> balance = bankActions.withDraw(balance, scanner);
                case 3 -> balance = bankActions.topUp(balance, scanner);
                case 4 -> isOpened = false;
                default -> System.out.println("This choice does not exist. Please try again!");
            }
        }

        System.out.println("Thank you for using our Bank!");

    }
}
