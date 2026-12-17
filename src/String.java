import java.util.*;
class stringmethod
{
    static Scanner sc =new Scanner(System.in);
    public static void main(String[]args)
    {
        String name = "Guna bharathi";
        System.out.println(name);

        //length
        String a = "Java programming";
        System.out.println(a.length());

        //touppercase
        String a1 = "java programming";
        System.out.println(a1.toUpperCase());

        //tolowercase
        String a2 = "JAVA PROGRAMMING";
        System.out.println(a2.toLowerCase());

        //charAt
        String a3 = "Java programming";
        System.out.println(a3.charAt(10));

        //equals
        String a4 = "Java programming";
        String b4 = "Java programming";
        System.out.println(a4.equals(b4));

        //equalsignorecase
        String a5 = "Java programming";
        String b5 = "Javaf programming";
        System.out.println(a5.equalsIgnoreCase(b5));

        //contains
        String a6 = "Java programming";
        System.out.println(a6.contains("Java"));
        System.out.println(a6.contains("Guna"));

        //startswith
        String a7 = "Java programming";
        System.out.println(a7.startsWith("Java"));

        //endwith
        String a8 = "Java programming";
        System.out.println(a8.endsWith("programming"));

        //substring
        String a9 = "Java programming";
        System.out.println(a9.substring(0,7));

        //concat
        String a10 = "Java";
        String a11 = "Programming";
        System.out.println(a10.concat(a11));

        //Replace
        String a12 = "Java Programming";
        System.out.println(a12.replace("Java","Python"));

        //Trim
        String a13 = "     Java Programming        ";
        System.out.println(a13.trim());

        //Indexof
        String a14 = "Java Programming";
        System.out.println(a14.indexOf("g"));

        //isEmpty
        String a15 = "";
        System.out.println(a15.isEmpty());












    }

}
