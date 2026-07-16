public class QuickSort100000 {
    public static void main(String[] args) {
        int[] arr = new java.util.Random().ints(100000, 0, 1000000).toArray();
        long start = System.nanoTime();
        
        quickSort(arr, 0, arr.length - 1);
        
        double ms = (System.nanoTime() - start) / 1_000_000.0;
        System.out.printf("Quick Sort (100,000) took: %.3f ms%n", ms);
    }

    static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i]; arr[i] = arr[j]; arr[j] = temp;
            }
        }
        int temp = arr[i + 1]; arr[i + 1] = arr[high]; arr[high] = temp;
        return i + 1;
    }
}