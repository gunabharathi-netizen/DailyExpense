import java.util.*;
class stringBuilder
{
    static Scanner sc =new Scanner(System.in);
    public static void main(String[]args)
    {
        StringBuilder str = new StringBuilder("Hi");

        //append
        str.append(" Guna");
        System.out.println(str);

        //insert
        StringBuilder str1 = new StringBuilder("Hi");
        str1.insert(2,"Guna");
        System.out.println(str1);

        //replace
        StringBuilder str2 = new StringBuilder("Java programming");
        str2.replace(0,4,"Python");
        System.out.println(str2);

        //delete
        StringBuilder str3 = new StringBuilder("Java programming");
        str3.delete(0,4);
        System.out.println(str3);

        //deleteCharAt
        StringBuilder str4 = new StringBuilder("Java programming");
        str4.deleteCharAt(5);
        System.out.println(str4);

        //reverse
        StringBuilder str5 = new StringBuilder("Java programming");
        str5.reverse();
        System.out.println(str5);

        //length
        StringBuilder str6 = new StringBuilder("Java programming");
        int result =  str6.length();
        System.out.println(result);

        ///CharAt
        StringBuilder str7 = new StringBuilder("Java programming");
        System.out.println(str7.charAt(5));

        //setCharAt
        StringBuilder str8 = new StringBuilder("Java programming");
        str8.setCharAt(1,'h');
        System.out.println(str8);

        //substring
        StringBuilder str9 = new StringBuilder("Java programming");
        String result6 = str9.substring(0,6);
        System.out.println(result6);













    }
}