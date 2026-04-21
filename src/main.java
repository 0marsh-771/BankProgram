import java.util.Scanner;

public class main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        BankActions bankActions = new BankActions(scanner, "random3434@gmail.com", 0000);

        boolean isAuthenticated = bankActions.isAuthenticated();

        System.out.println("-----------------");
        System.out.println("JAVA BANK PROGRAM");
        System.out.println("-----------------");

        while (isAuthenticated) {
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
                case 1 -> bankActions.showBalance();
                case 2 -> bankActions.withDraw();
                case 3 -> bankActions.topUp();
                case 4 -> isAuthenticated = false;
                default -> System.out.println("This choice does not exist. Please try again!");
            }
        }

        System.out.println("Thank you for using our Bank!");

    }
}
