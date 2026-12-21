import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

class Expense
{
    String date;
    String category;
    double amount;

    Expense(String date, String category, double amount)
    {
        this.date = date;
        this.category = category;
        this.amount = amount;
    }
}

class DailyExpenseTracker
{

    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) throws IOException {

        ArrayList<Expense> expenses = new ArrayList<>();

        while (true)
        {

            System.out.println("\n===== DAILY EXPENSE TRACKER =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Calculate Total Expense");
            System.out.println("4. Save Expense Details");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice)
            {

                case 1:
                    System.out.print("Enter Date: ");
                    String date = sc.nextLine();

                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter Amount: ");
                    double amount = sc.nextDouble();

                    expenses.add(new Expense(date, category, amount));

                    System.out.println("Expense Added Successfully!");
                    break;

                case 2:
                    System.out.println("\n----- EXPENSE DETAILS -----");

                    if (expenses.isEmpty())
                    {
                        System.out.println("No Expenses Found!");
                    }
                    else
                    {
                        for (Expense e : expenses)
                        {
                            System.out.println("Date: " + e.date);
                            System.out.println("Category: " + e.category);
                            System.out.println("Amount: Rs." + e.amount);
                            System.out.println("----------------------");
                        }
                    }
                    break;

                case 3:
                    double total = 0;

                    for (Expense e : expenses)
                    {
                        total = total + e.amount;
                    }

                    System.out.println("Total Expense: Rs." + total);
                    break;

                case 4:
                    FileWriter fw = new FileWriter("expenses.txt");

                    for (Expense e : expenses)
                    {
                        fw.write(e.date + "," + e.category + "," + e.amount + "\n");
                    }

                    fw.close();

                    System.out.println("Expense Details Saved Successfully!");
                    break;

                case 5:
                    System.out.println("Thank You for Using Expense Tracker!");
                    return;

                default:
                    System.out.println("Invalid Choice! Try Again.");
            }
        }

    }
}