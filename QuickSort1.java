import java.util.Scanner;

public class QuickSort1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter the elements of an array");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        QuickSort(arr, 0, n - 1);

        System.out.println("Sorted Array:");

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

    }

    public static int partition(int[] arr, int low, int high) {

        int pivot = arr[low];
        int i = low;
        int j = high;

        while (i < j) {
            while (i < high && arr[i] <= pivot) {
                i++;
            }
            while (arr[j] > pivot) {
                j--;
            }
            if (i < j) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
                j--;

            }

        }

        int temp = arr[low];
        arr[low] = arr[j];
        arr[j] = temp;
        return j;
    }

    public static void QuickSort(int[] arr, int low, int high) {
        if (low < high) {

            int j = partition(arr, low, high);

            QuickSort(arr, low, j);

            QuickSort(arr, j + 1, high);

        }
    }

}