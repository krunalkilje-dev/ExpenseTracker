import java.util.Scanner;

public class Main {
        public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    while (true) {

        System.out.println("\n===== EXPENSE TRACKER =====");
        System.out.println("1. Add Expense");
        System.out.println("2. List Expenses");
        System.out.println("3. Exit");

        System.out.print("Choose an option: ");
        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {

            case 1:
                ExpenseManager.addExp();
                break;

            case 2:
                ExpenseManager.listExp();
                break;

            case 3:
                System.out.println("Exiting...");
                sc.close();
                return;

            default:
                System.out.println("Invalid choice!");
        }
    }
    }
}