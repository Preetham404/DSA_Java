
import java.util.*;
public class BubbleSort {
  public static void bubbleSort(int arr[])  
  {
    for(int turn=0;turn<arr.length-1;turn++)
    {int swaps=0;
        for(int j=0;j<arr.length-1-turn;j++)
        {
if(arr[j]>arr[j+1])

{
    // Swap
    int temp=arr[j];
    arr[j]=arr[j+1];
    arr[j+1]=temp;
swaps++;
}System.out.print(swaps);
        }
    }
  }
// To print the sorted array
public static void printArr(int arr[]){
    for(int i=0;i<arr.length;i++)
    {
System.out.print(arr[i]+" ");
    }
    System.out.println();
}
public static void main(String args[])

{
    int arr[]={2,1,3,4,5};
    bubbleSort(arr);
    printArr(arr);
}

}
