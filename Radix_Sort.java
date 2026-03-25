public class Radix_Sort {
    public static int[] radixSort(int[] A, int d) {
        for (int pos = 1; pos <= d; pos++) {
            A = countingSort(A, pos);
        }
        return A;
    }

    private static int[] countingSort(int[] A, int pos) {
        int[] count = new int[10];
        int[] output = new int[A.length];
        for (int i = 0; i < A.length; i++) {
            int digit = getDigit(A[i], pos);
            count[digit] = count[digit] + 1;
        }
        for (int i = 1; i < 10; i++) {
            count[i] = count[i] + count[i - 1];
        }
        for (int i = A.length - 1; i >= 0; i--) {
            int digit = getDigit(A[i], pos);

            output[count[digit] - 1] = A[i];
            count[digit] = count[digit] - 1;
        }
        return output;
    }

    private static int getDigit(int number, int pos) {
        return (number / (int)Math.pow(10, pos - 1)) % 10;
    }
}
