import java.util.Arrays;

public class MergeSort {

    // Merge Sort Function
    public static void mergeSort(int[] arr, int left, int right) {

        // Base Case
        if (left >= right) {
            return;
        }

        // Find Middle Index
        int mid = left + (right - left) / 2;

        // Sort Left Half
        mergeSort(arr, left, mid);

        // Sort Right Half
        mergeSort(arr, mid + 1, right);

        // Merge Both Sorted Halves
        merge(arr, left, mid, right);
    }

    // Merge Function
    public static void merge(int[] arr, int left, int mid, int right) {

        int n1 = mid - left + 1;
        int n2 = right - mid;

        // Temporary Arrays
        int[] L = new int[n1];
        int[] R = new int[n2];

        // Copy Left Half
        for (int i = 0; i < n1; i++) {
            L[i] = arr[left + i];
        }

        // Copy Right Half
        for (int j = 0; j < n2; j++) {
            R[j] = arr[mid + 1 + j];
        }

        // Pointers
        int i = 0;
        int j = 0;
        int k = left;

        // Compare and Merge
        while (i < n1 && j < n2) {

            if (L[i] <= R[j]) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }

            k++;
        }

        // Copy Remaining Left Elements
        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }

        // Copy Remaining Right Elements
        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }

    public static void main(String[] args) {

        int[] arr = {450, 1200, 800, 650, 300, 1500};

        mergeSort(arr, 0, arr.length - 1);

        System.out.println(Arrays.toString(arr));
    }
}


    
