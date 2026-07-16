public class BubbleSort100000 {
    public static void main(String[] args) {
        int[] arr = new java.util.Random().ints(100000, 0, 1000000).toArray();
        long start = System.nanoTime();
        
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        
        double ms = (System.nanoTime() - start) / 1_000_000.0;
        System.out.printf("Bubble Sort (100,000) took: %.3f ms%n", ms);
    }
}