import static java.lang.Math.min;
public class Merge_Sort {
    public static void mergeSort (int[] array) {
        int n = array.length;
        int[] temp = new int[n];
        int currSize = 1;
        while (currSize < n) {
            int leftStart = 0;
            while (leftStart < n - 1) {
                int mid = min(leftStart + currSize - 1, n -1);
                int rightEnd = min(leftStart + 2 * currSize - 1, n -1);
                merge(array, temp, leftStart, mid, rightEnd);
                leftStart = leftStart + 2 * currSize;
            }
            currSize = 2 * currSize;
        }
    }

    private static void merge (int[] array, int[] temp, int left, int mid, int right) {
        int i = left;
        int j = mid + 1;
        int k = left;
        while (i <= mid && j <= right) {
            if (array[i] <= array[j]) {
                temp[k] = array[i];
                i = i + 1;
            }
            else {
                temp[k] = array[j];
                j = j + 1;
            }
            k = k + 1;
        }
        while (i <= mid) {
            temp[k] = array[i];
            i = i + 1;
            k = k + 1;
        }
        while (j <= right) {
            temp[k] = array[j];
            j = j + 1;
            k = k + 1;
        }
        for (i = left; i <= right; i++) {
            array[i] = temp[i];
        }
    }
}
