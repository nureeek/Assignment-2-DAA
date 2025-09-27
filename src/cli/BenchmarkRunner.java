package cli;

import algorithms.InsertionSort;
import metrics.PerformanceTracker;

import java.util.Random;

public class BenchmarkRunner {
    public static void main(String[] args) {
        int[] sizes = {100, 1000, 10000};

        for (int n : sizes) {
            int[] arr = generateRandomArray(n);
            PerformanceTracker tracker = new PerformanceTracker();
            InsertionSort sorter = new InsertionSort(tracker);

            long start = System.nanoTime();
            sorter.sort(arr);
            long end = System.nanoTime();

            System.out.println("n = " + n);
            System.out.println("Time (ms): " + (end - start) / 1_000_000.0);
            System.out.println(tracker);
            System.out.println("------------------------");
        }
    }

    private static int[] generateRandomArray(int n) {
        Random rand = new Random();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = rand.nextInt(10000);
        }
        return arr;
    }
}
