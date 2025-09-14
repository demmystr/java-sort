package app;

class ArrayUtils {

    // --- Merge Sort (in-place with auxiliary buffer) ---
    public static void mergeSort(int[] array) {
        if (array == null || array.length < 2) return;
        int[] temp = new int[array.length];
        mergeSort(array, temp, 0, array.length - 1);
    }

    private static void mergeSort(int[] a, int[] temp, int left, int right) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        mergeSort(a, temp, left, mid);
        mergeSort(a, temp, mid + 1, right);
        merge(a, temp, left, mid, right);
    }

    private static void merge(int[] a, int[] temp, int left, int mid, int right) {
        // Copy to temp
        for (int i = left; i <= right; i++) temp[i] = a[i];

        int i = left;      // pointer for left half
        int j = mid + 1;   // pointer for right half
        int k = left;      // write pointer back to a

        // Merge from temp back into a
        while (i <= mid && j <= right) {
            if (temp[i] <= temp[j]) a[k++] = temp[i++];
            else                    a[k++] = temp[j++];
        }
        // Copy remaining left half (right half already in place if any)
        while (i <= mid) a[k++] = temp[i++];
    }

    // --- Iterative Binary Search ---
    // Returns index of target if found, otherwise -1.
    public static int binarySearch(int[] array, int target) {
        if (array == null || array.length == 0) return -1;
        int lo = 0, hi = array.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (array[mid] == target) return mid;
            if (array[mid] < target)  lo = mid + 1;
            else                      hi = mid - 1;
        }
        return -1;
    }
}
