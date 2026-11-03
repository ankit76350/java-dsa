package arrayandarraylist;

class Max {
    public static void main(String[] args) {
        int[] arr = { 12313, 48210, 5368, 02, 245 };

        System.out.println(findMax(arr));
        System.out.println(findMaxInRange(arr, 2, 3));
    }

    static int findMax(int[] arr) {
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (max <= arr[i]) {
                max = arr[i];
            }
        }

        return max;
    }

    static int findMaxInRange(int[] arr, int min, int max) {
        int maxVal = Integer.MIN_VALUE;
        for (int i = min; i <= max; i++) {
            if (maxVal<= arr[i]) {
                maxVal = arr[i];
            }
        }
        return maxVal;
    }

}
