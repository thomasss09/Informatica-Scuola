public class HeapSort {

    public static void heapSort(int[] arr){
        if(arr == null || arr.length == 1){
            return;
        }
        int a = arr.length;
        for (int i = 0; i < a; i++) {
            heapify(arr , a ,i);
        }
        for (int i = a-1; i > 0; i--) {
            swap(arr , 0 , i);
            heapify(arr , i , 0);
        }
    }


    public static void heapify(int[] arr , int lenght , int i){ 
        int largest = i;
        int left = 2*i + 1;
        int right = 2*i + 2;

        if(left < lenght && arr[left] > arr[largest]){
            largest = left;
        }
        if(right < lenght && arr[right] > arr[largest]){
            largest = right;
        }
        if(largest != i){
            swap(arr , i , largest);
            heapify(arr , lenght , largest);
        }
    }
    public static void swap(int[] arr , int i , int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
