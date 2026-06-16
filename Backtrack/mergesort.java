package Backtrack;

public class mergesort {
    public static void conquer(int arr[], int si, int mid, int ei) {
        int mergearr[] = new int[ei - si + 1];
        int idx1 = si, idx2 = mid + 1, x = 0;

        while (idx1 <= mid && idx2 <= ei) {
            if (arr[idx1] < arr[idx2])
                mergearr[x++] = arr[idx1++];
            else
                mergearr[x++] = arr[idx2++];
        }

        while (idx1 <= mid)
            mergearr[x++] = arr[idx1++];
        while (idx2 <= ei)
            mergearr[x++] = arr[idx2++];

        for (int k = 0, j = si; k < mergearr.length; k++, j++) {
            arr[j] = mergearr[k];
        }
    }

    public static void divide(int arr[], int si, int ei) {
        if (si >= ei) {
            return;
        }
        int mid = si + (ei - si) / 2;

        divide(arr, si, mid);
        divide(arr, mid + 1, ei);
        conquer(arr, si, mid, ei);
    }

    public static void main(String args[]) {
        int arr[] = { 6, 3, 9, 5, 2, 8 };
        int n = arr.length;
        divide(arr, 0, n - 1);
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");

        }
        System.out.println();
    }

}
