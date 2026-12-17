import java.util.Arrays;
static Scanner sc=new Scanner(System.in);
public static void main(String[]args)
{
    //Task 1
    int [] task = {45, 12, 89, 23, 5};
    Arrays.sort(task);
    System.out.println(Arrays.toString(task));

    //Task 2
    int [] arr1 = {10,20,30,40,50};
    int [] arr2 = {10,20,30,40,50,60};

    if(Arrays.equals(arr1,arr2))
    {
        System.out.println("Both are Equals");
    }
    else
    {
        System.out.println("Both are not Equal");
    }

    //Task 3
    int [] arr_size = new int[5];
    Arrays.fill(arr_size,50);
    System.out.println(Arrays.toString(arr_size));

    //Task 4
    int [] arr_search = {10,20,30,60,50,40,78};
    int result = Arrays.binarySearch(arr_search,30);
    System.out.println(result);

    //Task 5
    int [] array_copy = {30,40,50,70,90,100};
    int [] array_new = Arrays.copyOf(array_copy,6);

    System.out.println(Arrays.toString(array_copy));
    System.out.println(Arrays.toString(array_new));

    //Task 6
    int [] emp_salary1 = {20000,40000,50000,7000,7890};
    int [] emp_salary2 = {20000,40000,50000,7000,7890};

    if(Arrays.equals(emp_salary1,emp_salary2))
    {
        System.out.println("Both employees salary are Equals");
    }
    else
    {
        System.out.println("Both employees salary are Not Equals");
    }

    //Task 7
    int [] product_price = {500,1900,7800,4500,7890};
    int [] arr_copy = Arrays.copyOf(product_price,5);

    System.out.println(Arrays.toString(product_price));
    System.out.println(Arrays.toString(arr_copy));

    Arrays.sort(arr_copy);
    System.out.println("Sort array :" + Arrays.toString(arr_copy));

    //Task 8
    int[] marks = {78, 92, 65, 88, 74, 81, 95, 69, 83, 72};
    int[] sortedMarks = new int[marks.length];

    Arrays.fill(sortedMarks, 0);
    System.out.println("New array filled with zeros: " + Arrays.toString(sortedMarks));

    System.arraycopy(marks, 0, sortedMarks, 0, marks.length);
    Arrays.sort(sortedMarks);

    System.out.println("Original marks: " + Arrays.toString(marks));
    System.out.println("Copied and sorted marks: " + Arrays.toString(sortedMarks));

    //Task 9
    int [] productIds = {101, 205, 310, 422, 587, 640, 755};
    System.out.println("Product ID's are :" + Arrays.toString(productIds));

    System.out.print("Enter a product ID to search for: ");
    int searchId = sc.nextInt();

    int index = Arrays.binarySearch(productIds, searchId);

    if (index >= 0)
    {
        System.out.println("Product ID found at index " + index);
    }
    else
    {
        System.out.println("Product ID not found.");
    }












}

void main() {
}