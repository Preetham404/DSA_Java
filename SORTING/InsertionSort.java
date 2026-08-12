
public class InsertionSort {
    public static void Insertionsort(int arr[])
    {
        for(int i=1;i<arr.length;i++ )
        {
            int curr=arr[i];
            int prev=i-1;
            // Finding out the correct position to insert
            while(prev>=0 && arr[prev]>curr){
                arr[prev+1]=arr[prev];
                prev--;
            }
            // Insertion
            arr[prev+1]=curr;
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
   Insertionsort(arr);
    printArr(arr);
}

}


