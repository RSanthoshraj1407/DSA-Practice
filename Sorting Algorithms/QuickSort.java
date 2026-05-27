package JavaBasics;
import java.util.Scanner;
import java.util.ArrayList;


public class QuickSort {

    public int FindPivotIndex(int[] arr, int low, int high){
        int left_pointer = low;
        int right_pointer = high;
        int pivot = arr[low];
        int temp;

        while(left_pointer < right_pointer) {
            while (arr[left_pointer] <= pivot && left_pointer < high) {
                left_pointer++;
            }
            while (arr[right_pointer] > pivot && right_pointer > low) {
                right_pointer--;
            }
            if(left_pointer < right_pointer) {
                temp = arr[right_pointer];
                arr[right_pointer] = arr[left_pointer];
                arr[left_pointer] = temp;
            }
        }
        temp = arr[right_pointer];
        arr[right_pointer] = arr[low];
        arr[low] = temp;
        return right_pointer;
    }
    public void quick_Sort(int[] arr, int low, int high){

        if(low < high) {
            int partition = FindPivotIndex(arr, low, high);
            quick_Sort(arr, low, partition - 1);
            quick_Sort(arr, partition + 1, high);
        }
        return;
    }

    public static void main(){
        QuickSort QS = new QuickSort();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no.of.array elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements: ");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        QS.quick_Sort(arr, 0, n-1);
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
