package JavaBasics;
import java.util.Scanner;

public class SelectionSort {
    public void selection_sort(int[] arr){
        for(int i = 0; i < arr.length - 1; i++){
            int min_index = i;
            for(int j = i; j < arr.length; j++){
                if(arr[min_index] > arr[j]){
                    min_index = j;
                }
            }
            int temp = arr[min_index];
            arr[min_index] = arr[i];
            arr[i] = temp;
        }
    }

    public static void main(String[] args){
        SelectionSort SS = new SelectionSort();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no.of.array elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the array elements: ");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        SS.selection_sort(arr);
        System.out.print("Sorted Array is: ");
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
