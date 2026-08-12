import java.util.Arrays;
import java.util.Collections;
public class InbuiltSort {
     // To print the sorted array
public static void printArr(Integer arr[]){
    for(int i=0;i<arr.length;i++)
    {
System.out.print(arr[i]+" ");
    }
    System.out.println();
}
public static void main(String args[])

{
   
    Integer arr[]={7,1,4,5,6,0};
//    Arrays.sort(arr); //Only to sort in asscending order
//    Arrays.sort(arr,0,3);
   Arrays.sort(arr,Collections.reverseOrder());//To sort in decending order also we use "Integer" object instead of "int" for this.
     printArr(arr);
}
}
