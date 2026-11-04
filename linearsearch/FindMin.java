package linearsearch;

class FindMin {
    public static void main(String[] args) {
        int[] arr = { 12, 45, 67, 89, 13, 43, 78, 1, 34 };
        int target = 89;

        int start= 0;
        int end = arr.length;

        System.out.println(findMinVal(arr, target, start, end));
        // System.out.println(arr[findMinVal(arr, target, start, end)]);
    }


        static int findMinVal(int[] arr1, int target, int start, int  end) {
            int minVal =Integer.MAX_VALUE;
        for (int i = start; i < end; i++) {
            if (minVal >= arr1[i]) {
                 minVal = arr1[i];
            }
        }
        return minVal;
    }


}
