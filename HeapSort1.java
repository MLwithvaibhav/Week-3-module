import java.util.Scanner;

public class HeapSort1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter the elements of an array");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        heapSort(arr, n);

        System.out.println();
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();

        System.out.println("Fastest :" + arr[0] );
        System.out.println();

        System.out.println("Slowest :" + arr[n-1]);
        System.out.println();

        int sum = 0;
        for(int i=0; i<n; i++){
            sum += arr[i];
        }
        int average = sum/n;
        System.out.println("Average :" + average);
        System.out.println();

        int count = 0;
        for(int i = 0; i<n; i++){
            if(arr[i] < average){
                count = count + 1;
            }


        }System.out.println("Cases faster than average : " + count);
        System.out.println();

        System.out.println("Percentage : " + (count * 100.0)/n);
        System.out.println();




    }

    public static void heapify(int[] arr, int n, int i) {

        int leftChild = 2 * i + 1;
        int rightChild = 2 * i + 2;

        int largest = i;

        if (leftChild < n && arr[leftChild] > arr[largest]) {
            largest = leftChild;
        }

        if (rightChild < n && arr[rightChild] > arr[largest]) {
            largest = rightChild;
        }

        if (largest != i) {
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;

            heapify(arr, n, largest);
        }

    }

    public static void buildHeapify(int[] arr, int n) {

        int lastNonLeaf = (n / 2) - 1;

        for (int i = lastNonLeaf; i >= 0; i--) {
            heapify(arr, n, i);
        }
    }

    public static void heapSort(int[] arr, int n) {

        buildHeapify(arr, n); // calling buildheapify method to build heap

        for (int i = n - 1; i > 0; i--) {
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            heapify(arr, i, 0);
        }
    }

}