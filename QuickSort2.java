import java.util.Scanner;

public class QuickSort2 {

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

        for (int i = n - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();

        System.out.println("The top 5 trade values are ");
        System.out.println(arr[n-1]);
        System.out.println(arr[n-2]);
        System.out.println(arr[n-3]);
        System.out.println(arr[n-4]);
        System.out.println(arr[n-5]);
        System.out.println();

        int average = (arr[n-1]+arr[n-2]+arr[n-3]+arr[n-4]+arr[n-5])/5;
        System.out.println("The average of top 5 = " + average);

        System.out.println();

        int sum = 0;
        for(int i = 0; i<n; i++){
            sum = sum+arr[i];
        }
        int arrAvg = sum/n;

        int count = 0;
        for(int i = 0; i<n; i++){
            if(arr[i] > arrAvg){
                count = count + 1;
            }
        }System.out.println("The values above overall average = " + count);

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