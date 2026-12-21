import java.util.Arrays;

class ManualArrayAppend {
    static long[] append(long[] arr, long value) {
        if (arr == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }

        long[] next = new long[arr.length + 1];
        for (int i = 0; i < arr.length; i++) {
            next[i] = arr[i];
        }
        next[arr.length] = value;
        return next;
    }

    public static void main(String[] args) {
        long[] a1 = {10L, 20L, 30L};
        System.out.println(Arrays.toString(append(a1, 40L)));

        long[] a2 = {};
        System.out.println(Arrays.toString(append(a2, 99L)));

        System.out.println(Arrays.toString(append(null, 5L)));
    }
}