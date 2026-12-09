import java.util.ArrayList;
import java.util.Scanner;

class ExpenseManager{
    static ArrayList<Expense> expenses = new ArrayList<>();
    static  Scanner sc = new Scanner(System.in);

    public static void addExp(){
        System.out.println("Enter Despcription:");
        String description = sc.nextLine();

        System.out.println("Enter Amount:");
        double amount = sc.nextDouble();

        sc.nextLine();

        int id = expenses.size()+1;
        Expense expense = new Expense(id, description, amount);
        expenses.add(expense);

        System.out.println("Expense added successfully! (ID: " + id + ")");
    }
    public static void listExp() {

    if (expenses.isEmpty()) {
        System.out.println("No expenses found!");
        return;
    }

   System.out.printf("%-5s %-15s %-25s %10s%n",
        "ID", "Date", "Description", "Amount");

System.out.println("------------------------------------------------------------");

for (Expense e : expenses) {
    System.out.printf("%-5d %-15s %-25s %10.2f%n",
            e.getId(),
            e.getDate(),
            e.getDescription(),
            e.getAmount()
    );
}
}

}
