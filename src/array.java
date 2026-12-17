import java.util.Arrays;
public static void main(String[] args)
{
    int [] array  = {10,20,30,40,50};

    //print array values
    for (int i=0;i<array.length;i++)
    {
        System.out.println(array[i]);
    }

    for (int x:array)
    {
        System.out.println(x);
    }

    String [] str = {"Guna","Raj","Praveen","Kumar"};
    System.out.println(Arrays.toString(str));

    for (int i=0;i<str.length;i++)
    {
        System.out.println(str[i]);
    }

    //Sort the array
    int [] arr_sort = {45,78,34,23,546};
    Arrays.sort(arr_sort);
    System.out.println(Arrays.toString(arr_sort));

    //Array Equals method
    int [] arr1 = {10,20,30,40};
    int [] arr2 = {10,20,30,40,50};
    System.out.println(Arrays.equals(arr1,arr2));

    //Array Index value
    int [] arrr = {20,25,40,67,89,90};
    System.out.println(arrr[0]);
    System.out.println(arrr[1]);
    System.out.println(arrr[2]);
    System.out.println(arrr[3]);
    System.out.println(arrr[4]);
    System.out.println(arrr[5]);

    //Copyof
    int [] arr = {10,20,30,40,50};
    int [] result=Arrays.copyOf(arr,5);
    System.out.println(Arrays.toString(arr));
    System.out.println(Arrays.toString(result));

    //Binary_search
    int [] arr_binary={10,20,30,40,50};
    int result1=Arrays.binarySearch(arr_binary,40);
    System.out.println(result1);

    //copy of range
    int [] arr_copy={10,20,30,40,50};
    int [] result2=Arrays.copyOfRange(arr_copy,1,4);
    System.out.println(Arrays.toString(result2));

    //Arrays fill
    int [] arr_fill = new int [3];
    Arrays.fill(arr_fill,35);
    System.out.println(Arrays.toString(arr_fill));







}