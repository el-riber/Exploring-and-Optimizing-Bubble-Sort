import java.util.Arrays;
import java.util.Random;

public class BubbleSortDemo {

    /*
     * Basic Bubble Sort.
     * This is the standard version we usually learn first.
     * It just keeps going through the array and swapping anything that's out of order.
     * It doesn’t stop early even if the array becomes sorted before finishing all passes.
     */
    public static void bubbleSortBasic(int[] arr) {
        int n = arr.length;

        // We make n-1 passes regardless of how sorted the array already is
        for (int pass = 0; pass < n - 1; pass++) {
            // Go through the array and compare neighbors
            for (int i = 0; i < n - 1 - pass; i++) {
                // If they're out of order, swap them
                if (arr[i] > arr[i + 1]) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                }
            }
        }
    }

    /*
     * Optimized Bubble Sort.
     * I added a "swapped" flag so the algorithm can quit early if the array is already sorted.
     * This makes the best-case scenario much faster because it won’t keep looping for no reason.
     */
    public static void bubbleSortOptimized(int[] arr) {
        int n = arr.length;

        for (int pass = 0; pass < n - 1; pass++) {

            boolean swapped = false;   // track if we actually swapped something during this pass

            // Go through the array just like the basic version
            for (int i = 0; i < n - 1 - pass; i++) {
                if (arr[i] > arr[i + 1]) {
                    // Normal swap
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;

                    swapped = true; // we did a swap, so the array was not fully sorted yet
                }
            }

            // If no swaps happened, then everything is already sorted → stop early
            if (!swapped) {
                break;
            }
        }
    }

    // ---------------- Helper methods I used for testing ----------------

    private static int[] copy(int[] arr) {
        return Arrays.copyOf(arr, arr.length);
    }

    // Random array generator (good for general testing)
    private static int[] generateRandomArray(int size, int maxValue) {
        Random random = new Random();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(maxValue);
        }
        return arr;
    }

    // Sorted ascending array (best-case test)
    private static int[] generateSortedAscending(int size) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = i;
        }
        return arr;
    }

    // Descending array (worst-case test)
    private static int[] generateSortedDescending(int size) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = size - i;
        }
        return arr;
    }

    // All elements equal (tests stability and behavior on uniform values)
    private static int[] generateAllEqual(int size, int value) {
        int[] arr = new int[size];
        Arrays.fill(arr, value);
        return arr;
    }

    // Simple sorted check to confirm I didn’t mess anything up
    private static boolean isSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1] > arr[i]) {
                return false;
            }
        }
        return true;
    }

    // Measure time for the basic version
    private static long measureBasic(int[] original) {
        int[] arr = copy(original);
        long start = System.nanoTime();
        bubbleSortBasic(arr);
        long end = System.nanoTime();
        return (end - start) / 1_000_000;
    }

    // Measure time for the optimized version
    private static long measureOptimized(int[] original) {
        int[] arr = copy(original);
        long start = System.nanoTime();
        bubbleSortOptimized(arr);
        long end = System.nanoTime();
        return (end - start) / 1_000_000;
    }

    // Just a small helper so I can print arrays more easily
    private static void printArray(String label, int[] arr) {
        System.out.println(label + Arrays.toString(arr));
    }


    // ---------------------- MAIN: RUN ALL TESTS ----------------------

    public static void main(String[] args) {

        int size = 20;      // small size so I can see the output clearly
        int perfSize = 5000; // bigger size just for timing

        // ------------------ 1. Random Array ------------------
        int[] randomArray = generateRandomArray(size, 100);
        System.out.println("=== Random Array (Basic vs Optimized) ===");
        printArray("Original: ", randomArray);

        int[] randomBasic = copy(randomArray);
        int[] randomOpt = copy(randomArray);

        bubbleSortBasic(randomBasic);
        bubbleSortOptimized(randomOpt);

        printArray("Basic    : ", randomBasic);
        printArray("Optimized: ", randomOpt);
        System.out.println();


        // ------------------ 2. Already Sorted ------------------
        int[] sortedArray = generateSortedAscending(size);
        System.out.println("=== Already Sorted Array (Best Case) ===");

        printArray("Original: ", sortedArray);

        int[] sortedBasic = copy(sortedArray);
        int[] sortedOpt = copy(sortedArray);

        bubbleSortBasic(sortedBasic);
        bubbleSortOptimized(sortedOpt);

        printArray("Basic    : ", sortedBasic);
        printArray("Optimized: ", sortedOpt);
        System.out.println();


        // ------------------ 3. Descending ------------------
        int[] descendingArray = generateSortedDescending(size);
        System.out.println("=== Descending Array (Worst Case) ===");

        printArray("Original: ", descendingArray);

        int[] descBasic = copy(descendingArray);
        int[] descOpt = copy(descendingArray);

        bubbleSortBasic(descBasic);
        bubbleSortOptimized(descOpt);

        printArray("Basic    : ", descBasic);
        printArray("Optimized: ", descOpt);
        System.out.println();


        // ------------------ 4. All Equal ------------------
        int[] equalArray = generateAllEqual(size, 7);
        System.out.println("=== All Elements Equal ===");

        printArray("Original: ", equalArray);

        int[] equalBasic = copy(equalArray);
        int[] equalOpt = copy(equalArray);

        bubbleSortBasic(equalBasic);
        bubbleSortOptimized(equalOpt);

        printArray("Basic    : ", equalBasic);
        printArray("Optimized: ", equalOpt);
        System.out.println();


        // ------------------ 5. Empty Array ------------------
        int[] emptyArray = new int[0];
        System.out.println("=== Edge Case: Empty Array ===");
        printArray("Original: ", emptyArray);

        bubbleSortBasic(emptyArray);
        printArray("Basic    : ", emptyArray);

        bubbleSortOptimized(emptyArray);
        printArray("Optimized: ", emptyArray);

        System.out.println("Sorted? " + isSorted(emptyArray));
        System.out.println();


        // ------------------ 6. Single Element ------------------
        int[] singleArray = {42};
        System.out.println("=== Edge Case: Single Element ===");

        printArray("Original: ", singleArray);

        bubbleSortBasic(singleArray);
        printArray("Basic    : ", singleArray);

        int[] singleOpt = {42};
        bubbleSortOptimized(singleOpt);
        printArray("Optimized: ", singleOpt);

        System.out.println("Sorted? " + isSorted(singleArray));
        System.out.println();


        // ------------------ Performance Testing ------------------
        System.out.println("=== Performance Comparison (size = " + perfSize + ") ===");

        // random test
        int[] perfRandom = generateRandomArray(perfSize, 10000);

        long basicTime = measureBasic(perfRandom);
        long optTime = measureOptimized(perfRandom);

        System.out.println("Basic Bubble Sort time     : " + basicTime + " ms");
        System.out.println("Optimized Bubble Sort time : " + optTime + " ms");

        // best-case performance test
        int[] perfSorted = generateSortedAscending(perfSize);

        long basicBest = measureBasic(perfSorted);
        long optBest = measureOptimized(perfSorted);

        System.out.println("\nBest-case performance (sorted array):");
        System.out.println("Basic    : " + basicBest + " ms");
        System.out.println("Optimized: " + optBest + " ms");
    }
}
