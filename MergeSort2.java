import java.util.Scanner;

public class MergeSort2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter the elements of the array");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        mergeSort(arr, 0, n - 1);

        System.out.println("Sorted Array : ");

        for (int x : arr) {
            System.out.print(x + " ");
        }

        System.out.println();
        
        int median = arr[n / 2];
        System.out.println("Median of the given array is " + median);

        int count=0;
        for(int i = 0; i<n; i++){
            if(arr[i] > median){
                count++;
            }
        }
        System.out.println("Orders Above Median : " + count);

        int difference = arr[n-1] - arr[0];
        System.out.println("Difference of the given array is " + difference);

    }

    public static void mergeSort(int[] arr, int low, int high){

          if(low >= high)
              return;

          int mid = (low+high)/2;

          mergeSort(arr, low, mid);

          mergeSort(arr, mid+1, high);

          merge(arr, low, mid, high);
 

    }


    public static void merge(int[] arr, int low, int mid, int high){

        int n1 = (mid-low+1);
        int n2 = (high - mid);

        int[] left = new int[n1];
        int[] right = new int[n2];

        // Copy data to left arrays
        for(int i = 0; i<n1; i++){
            left[i] = arr[low+i];
        }

        // Copy elements to right array
        for(int j = 0; j<n2; j++){
            right[j] = arr[mid+1+j];
        }

        // Comparing and merging elements
        int i = 0;
        int j = 0;
        int k = low;
        while(i<n1 && j<n2){

            if(left[i] <= right[j]){
                arr[k] = left[i];
                i++;
            } else {
                arr[k] = right[j];
                j++;
            }
            k++;

        }while(i<n1){
            arr[k] = left[i];
            i++;
            k++;
        }
        while(j<n2){
            arr[k] = right[j];
            j++;
            k++;
        }

    }

}
