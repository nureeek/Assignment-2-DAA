package algorithms;

import metrics.PerformanceTracker;

public class InsertionSort {
    private PerformanceTracker tracker;

    public InsertionSort(PerformanceTracker tracker) {
        this.tracker = tracker;
    }

    public void sort(int[] arr) {
        int n = arr.length;

        for (int i = 1; i < n; i++) {
            int key = arr[i];
            tracker.incrementArrayAccesses();
            int j = i - 1;

            tracker.incrementComparisons();
            if (arr[j] <= key) {
                tracker.incrementArrayAccesses();
                continue;
            }

            while (j >= 0) {
                tracker.incrementComparisons();
                tracker.incrementArrayAccesses();
                if (arr[j] > key) {
                    arr[j + 1] = arr[j];
                    tracker.incrementArrayAccesses();
                    tracker.incrementSwaps();
                    j--;
                } else {
                    break;
                }
            }
            arr[j + 1] = key;
            tracker.incrementArrayAccesses();
        }
    }
}
