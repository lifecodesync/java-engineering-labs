class SecondLargest {
    static long secondLargest(long[] array) {
        if (array == null || array.length < 2) {
            throw new IllegalArgumentException("Array should have at least 2 elements.");
        }

        long largest = Long.MIN_VALUE;
        long second = Long.MIN_VALUE;
        boolean foundSecond = false;

        for (int i = 0; i < array.length; i++) {
            long x = array[i];
            if (x > largest) {
                if (largest != Long.MIN_VALUE) {
                    second = largest;
                    foundSecond = true;
                }
                largest = x; // runs even on the first element!
            } else if (x < largest && x > second) {
                second = x;
                foundSecond = true;
            }
        }

        if (!foundSecond) {
            throw new IllegalArgumentException("Need at least 2 distinct values.");
        }
        return second;
    }

    public static void main(String[] args) {
        long[] array = {50L,50L};
        long ans = secondLargest(array);
        System.out.println("Second largest: " + ans);
    }
}