public class Main1 {
    public static void printArray(int[] arr){
        int n = arr.length;
        for (int i=0; i<n; ++i)
            System.out.print(arr[i] + " ");
        System.out.println();
    }
    public static void main(String[] args) {
        int[] arr = {12, 11, 13, 5, 6, 7};
        System.out.println("Array originale:");
        printArray(arr);

        HeapSort.heapSort(arr);

        System.out.println("Array ordinato:");
        printArray(arr);
        
    }
}
