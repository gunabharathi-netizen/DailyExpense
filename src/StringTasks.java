import java.util.Scanner;

public class StringTasks
{
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args)
    {
        //Task 1
        System.out.println("-----Employee Name Validation HR Application-----");

        System.out.print("Enter Employee Name :");
        String emp = sc.nextLine();

        int result = emp.length();
        System.out.print("Employee name length : " + result);

        System.out.println("  ");
        if (result <= 3)
        {
            System.out.println("It is Invalid Name");
        }
        else
        {
            System.out.print("It is Valid Name");
        }
        System.out.println("  ");

        System.out.print("Employee ID Card :");
        int ID = sc.nextInt();
        sc.nextLine();

        System.out.println("Employee ID is :" + ID);
        System.out.println("-----Done-----");

        //Task 2
        System.out.println("-----Employee Management-----");

        System.out.print("Enter Employee Name :");
        String employeeName = sc.nextLine();

        String result1 = employeeName.toUpperCase();

        System.out.println("Uppercase Name is : " + result1);
        System.out.println("Registration Successful");

        //Task 3
        System.out.println("-----Email Management Email Application-----");

        System.out.print("Enter your Email Address :");
        String email = sc.nextLine();

        String result2 = email.toLowerCase();
        System.out.print("LowerCase Email: " + result2);

        //Task 4
        System.out.println("-----Mobile Number Verification Banking Application-----");

        System.out.print("Enter Mobile Number :");
        String number = sc.nextLine();

        char firstdigit = number.charAt(0);
        System.out.println("First digit is :" + firstdigit);

        char lastdigit = number.charAt(9);
        System.out.println("Last digit is :" + lastdigit);

        if (firstdigit == '6' || firstdigit == '7' || firstdigit == '8' || firstdigit == '9')
        {
            System.out.println("First digit is 6, 7, 8, or 9");
        }
        else
        {
            System.out.println("First digit is not 6, 7, 8, or 9");
        }

        //Task 5
        System.out.println("=====Login Authentication Login Application=====");

        String username = "admin";

        System.out.print("Enter your Username :");
        String loginName = sc.nextLine();

        if (username.equals(loginName))
        {
            System.out.print("Login Successfully");
        }
        else
        {
            System.out.print("Login Failed");
        }
        System.out.println();

       //Task 6
        System.out.println("=====Department Verification HR Management=====");

        String department_name = "Java";

        System.out.print("Enter your Department name :");
        String departmentName = sc.nextLine();

        if (department_name.equalsIgnoreCase(departmentName))
        {
            System.out.println("Department Verified");
        }
        else
        {
            System.out.println("Department Not Verified");
        }

        //Task 7
       System.out.println("=====Job Search Job Portal=====");

        String availableJobs = "Python Developer, Java Developer, React Developer";

        System.out.print("Enter a technology: ");
        String technology = sc.nextLine();

        if (!technology.isEmpty() && availableJobs.toLowerCase().contains(technology.toLowerCase()))
        {
            System.out.println("Job Available");
        }
        else
        {
            System.out.println("Job Not Available");
        }
    }
}