import java.util.ArrayList;
import java.util.Scanner;

class Book
{
    int id;
    String name;
    String author;
    boolean isBorrowed;

    Book(int id, String name, String author)
    {
        this.id = id;
        this.name = name;
        this.author = author;
    }
}

class LibraryManagementSystem
{
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args)
    {
        ArrayList<Book> books = new ArrayList<>();
        boolean running = true;

        while (running)
        {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add New Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Borrow Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice)
            {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Book Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    books.add(new Book(id, name, author));
                    System.out.println("Book added successfully.");
                    break;

                case 2:
                    if (books.isEmpty())
                    {
                        System.out.println("No books are available.");
                    }
                    else
                    {
                        for (Book b : books)
                        {
                            System.out.println("Book ID: " + b.id);
                            System.out.println("Book Name: " + b.name);
                            System.out.println("Author: " + b.author);
                            System.out.println();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Book ID to search :");
                    int searchID = sc.nextInt();

                    boolean found = false;

                    for(Book b:books)
                    {
                        if (b.id == searchID)
                        {
                            System.out.println("Book Found");
                            System.out.println("Book ID: " + b.id);
                            System.out.println("Book Name: " + b.name);
                            System.out.println("Author: " + b.author);

                            break;

                        }
                    }
                    if(!found)
                    {
                        System.out.println("Book Not Found");
                    }
                    break;

                case 4:
                    System.out.println("Enter Book Id to Borrow :- ");
                    int borrowId = sc.nextInt();

                    boolean borrowed = false;

                    for (Book b:books)
                    {
                        if(b.id == borrowId)
                        {
                            if(!b.isBorrowed)
                            {
                                b.isBorrowed = true;
                                System.out.println("Book Borrowed Sucessfully!");
                            }
                        }
                    }
                case 5:
                    System.out.println("Enter Book ID to Return :-");
                    int returnId = sc.nextInt();

                    boolean returned = false;

                    for(Book b:books)
                    {
                        if(b.id == returnId)
                        {
                            if(b.isBorrowed)
                            {
                                b.isBorrowed = false;
                                System.out.println("Book Returned Sucessfully");
                            }
                        }
                    }
                case 6:
                    System.out.println("Thank you!");
            }
        }
        sc.close();
    }
}