package cli;

import algorithms.SelectionSort;
import metrics.PerformanceTracker;

public class BenchmarkRunner {

    public static void main(String[] args) {
        int[] sizes = {100, 1000, 10000, 100000};

        for (int size : sizes) {
            int[] arr = generateRandomArray(size);
            PerformanceTracker tracker = new PerformanceTracker();
            long startTime = System.nanoTime();

            SelectionSort.sort(arr, tracker);

            long endTime = System.nanoTime();
            System.out.println("Array size: " + size);
            System.out.println("Time: " + (endTime - startTime) + " ns");
            System.out.println("Comparisons: " + tracker.getComparisons());
            System.out.println("Swaps: " + tracker.getSwaps());
            System.out.println("Array accesses: " + tracker.getArrayAccesses());
            System.out.println();
        }
    }

    private static int[] generateRandomArray(int size) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = (int) (Math.random() * 1000);
        }
        return arr;
    }
}
