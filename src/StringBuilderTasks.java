import java.util.*;
class stringBuilderTasks
{
    static Scanner sc =new Scanner(System.in);
    public static void main(String[]args)
    {
        //Task 1
        StringBuilder first_name = new StringBuilder("Arun");
        first_name.append(" Kumar");
        System.out.println(first_name);

        //Task 2
        StringBuilder str1 = new StringBuilder("Student");
        str1.append(" Name :- Ravi");
        str1.append(" Course :- Java");
        System.out.println(str1);

        //Task 3
        StringBuilder str2 = new StringBuilder("9999999999");
        str2.insert(5,"-");
        System.out.println(str2);

        //Task 4
        StringBuilder str3 = new StringBuilder("user123");
        str3.replace(4,8,"2026");
        System.out.println(str3);

        //Task 5
        StringBuilder str4 = new StringBuilder("Laptop");
        str4.insert(0," Dell");
        System.out.println(str4);

        //Task 6
        StringBuilder str5 = new StringBuilder("Welcome123");
        str5.delete(0, 7);
        str5.insert(0, "***");
        System.out.println(str5);

        //Task 7
        StringBuilder str6 = new StringBuilder("john@gmail.com");
        str6.replace(5,10,"Yahoo");
        System.out.println(str6);

        //Task 8
        StringBuilder str7 = new StringBuilder("Java@Programming");
        str7.deleteCharAt(str7.indexOf("@"));
        System.out.println(str7);

        //Task 9
        StringBuilder str8 = new StringBuilder("Ramesh Kumar");
        str8.reverse();
        System.out.println(str8);

        //Task 10
        StringBuilder str9 = new StringBuilder("Your Cart");
        str9.append("-Laptop");
        str9.append("-Mobile");
        str9.append("-Headphones");
        System.out.print(str9);

        //Task 11
        StringBuilder str10 = new StringBuilder("EMP");
        str10.append(" 101");
        str10.append(" 102");
        str10.append(" 103");
        System.out.println(str10);

        //Task 12
        StringBuilder employeeId = new StringBuilder();

        for (int number = 101; number <= 103; number++)
        {
            employeeId.setLength(0);
            employeeId.append("EMP").append(number);
            System.out.println(employeeId);
        }

        //Task 13
        StringBuilder text = new StringBuilder("J a v a P r o g r a m");

        for (int i = 0; i < text.length(); i++)
        {
            if (text.charAt(i) == ' ')
            {
                text.deleteCharAt(i);
                i--;
            }
        }

        System.out.println(text);

        //Task 14
        StringBuilder str11 = new StringBuilder("Transaction");
        str11.append(" Successful");
        str11.append(" Amount: 5000");
        str11.append(" Status: Completed");
        System.out.println(str11);

        //Task 15
        StringBuilder str12 = new StringBuilder("Student Report");
        str12.append(" Student Name: Arun");
        str12.append(" Mark: 450");
        str12.append(" Result: Pass");
        System.out.println(str12);

        //Task 16
        StringBuilder fileName = new StringBuilder("Report_old.pdf");
        int start = fileName.indexOf("old");
        int end = start + "old".length();

        fileName.replace(start, end, "new");

        System.out.println(fileName);
    }
}