package JavaBasics;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class MergeSort {

    public void merge(int[] arr, int low, int mid, int high){
        ArrayList<Integer> temp = new ArrayList<>();
        int pointer1 = low;
        int pointer2 = mid + 1;
        while(pointer1 <= mid && pointer2 <= high){
            if(arr[pointer1] <= arr[pointer2]){
                temp.add(arr[pointer1]);
                pointer1++;
            }
            else{
                temp.add(arr[pointer2]);
                pointer2++;
            }
        }
        if(pointer1 > mid){
            while(pointer2 <= high){
                temp.add(arr[pointer2]);
                pointer2++;
            }
        }
        else{
            while(pointer1 <= mid){
                temp.add(arr[pointer1]);
                pointer1++;
            }
        }
        for(int i = low; i <= high; i++){
            arr[i] = temp.get(i - low);
        }
    }

    public void merge_Sort(int[] arr, int low, int high){
        //Base Case
        if(low == high)
            return;

        int mid = (low + high) / 2;
        merge_Sort(arr, low, mid);
        merge_Sort(arr, mid+1, high);
        merge(arr, low, mid, high);
    }

    public static void main(String[] args){
        MergeSort MS = new MergeSort();
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of array elements: ");
        n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements: ");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        MS.merge_Sort(arr, 0, n-1);

        System.out.println("Sorted Array: ");
        for(int element : arr){
            System.out.print(element + " ");
        }

    }
}
