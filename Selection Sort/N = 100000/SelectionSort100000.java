public class SelectionSort100000 {
    public static void main(String[] args) {
        int[] arr = new java.util.Random().ints(100000, 0, 1000000).toArray();
        long start = System.nanoTime();
        
        for (int i = 0; i < arr.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            int temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
        
        double ms = (System.nanoTime() - start) / 1_000_000.0;
        System.out.printf("Selection Sort (100,000) took: %.3f ms%n", ms);
    }
}