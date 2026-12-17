import java.util.*;
class bank
{
    static Scanner sc =new Scanner(System.in);
    public static void main(String[]args)
    {
        System.out.println("----Welcome to the bank software----");

        System.out.print("Bank name :-");
        String bank=sc.nextLine();

        System.out.print("Account number is :-");
        int accno=sc.nextInt();

        System.out.println("Your bank name is :-" + bank);
        System.out.println("Your bank account number is :-" + accno);

        int amount = 1000;
        System.out.println("Your amount is :" + amount);

        while (true)
        {
            System.out.println("---------Please choose---------");

            System.out.println("1.Deposite");
            System.out.println("2.Withdrawal");
            System.out.println("3.Check balanace");
            System.out.println("4.Exit");

            break;

        }

        System.out.println("Please Enter your choice :");
        int choice=sc.nextInt();

        switch(choice)
        {
            case 1:
                System.out.println("Deposite amount is :-");
                int deposit = sc.nextInt();

                if (deposit > 0)
                {

                    deposit += amount;
                    System.out.println("Deposit sucessfully");

                    System.out.println(deposit);
                }
                else
                {
                    System.out.println("Invalid Option");
                }

            case 2:
                System.out.println("Withrawal amount is :-");
                int withdrawal = sc.nextInt();

                while (true)
                {
                    withdrawal -= amount;

                    System.out.println("withdrawal sucessfully");

                    System.out.println(withdrawal);

                    break;
                }

            case 3:
                System.out.println("Your  amount is :-" + amount);
                break;

            case 4:
                System.out.println("EXIT Sucessfully");
                break;
        }
    }
}