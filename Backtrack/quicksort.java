package Backtrack;

public class quicksort {

    public static int partition(int arr[], int start, int end) {
        int pivot = arr[end];
        int i = start - 1;
        for (int j = start; j < end; j++) {
            if (arr[j] < pivot) {
                i++;
                int tem = arr[i];
                arr[i] = arr[j];
                arr[j] = tem;
            }
        }
        i++;
        int temp = arr[i];
        arr[i] = pivot;
        arr[end] = temp;
        return i;
    }

    public static void quick(int arr[], int start, int end) {
        if (start < end) {
            int pidx = partition(arr, start, end);
            quick(arr, start, pidx - 1);
            quick(arr, pidx + 1, end);
        }
    }

    public static void main(String args[]) {
        int arr[] = { 6, 3, 9, 5, 2, 8 };
        int n = arr.length;
        quick(arr, 0, n - 1);
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

}
